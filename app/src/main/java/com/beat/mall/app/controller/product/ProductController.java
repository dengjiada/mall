package com.beat.mall.app.controller.product;

import com.alibaba.fastjson.JSON;
import com.beat.mall.app.annotations.VerifiedUser;
import com.beat.mall.app.domain.ImageInfo;
import com.beat.mall.app.domain.product.ProductInfo;
import com.beat.mall.app.domain.product.ProductListVo;
import com.beat.mall.app.domain.product.ProductVo;
import com.beat.mall.app.domain.product.Wp;
import com.beat.mall.app.feign.product.CategoryClient;
import com.beat.mall.app.feign.product.ProductClient;
import com.beat.mall.app.feign.product.ProductTagRelationClient;
import com.beat.mall.app.feign.product.TagClient;
import com.beat.mall.common.entity.product.Category;
import com.beat.mall.common.entity.product.Product;
import com.beat.mall.common.entity.product.ProductTagRelation;
import com.beat.mall.common.entity.product.Tag;
import com.beat.mall.common.entity.user.User;
import com.beat.mall.common.utils.BaseUtil;
import com.beat.mall.common.utils.ImageUtil;
import com.beat.mall.common.utils.Response;
import com.beat.mall.common.utils.SpringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@RestController
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class ProductController {

    @Autowired
    private ProductClient productClient;

    @Autowired
    private CategoryClient categoryClient;

    @Autowired
    private ProductTagRelationClient productTagRelationClient;

    @Autowired
    private TagClient tagClient;

    @RequestMapping("/product/list")
    @ResponseBody
    public Response productList(@RequestParam(name = "keyword", required = false) String keyword,
                                @RequestParam(name = "wp", required = false) String wp) {
        //拿到pageSize
        String pageSize = SpringUtil.getProperty("application.pagesize");
        Integer page;
        Long lastId = null;
        if (wp == null) {
            //如果前端没有传wp，认为是第一页
            page = 1;
        } else {
            //如果前端传了wp，解析它，从中拿到page和keyword
            //Base64解码
            byte[] decode = Base64.getDecoder().decode(wp.getBytes(StandardCharsets.UTF_8));
            //反序列化
            Wp wpObj = JSON.parseObject(decode, Wp.class);
            lastId = wpObj.getLastId();
            //page要自增
            page = wpObj.getPage() + 1;
            keyword = wpObj.getKeyword();
        }
        List<Product> productList = productClient.pageForApp(lastId, page, Integer.parseInt(pageSize), keyword);
        Boolean isEnd = productList.size() < Integer.parseInt(pageSize);
        List<ProductInfo> productInfoList = new ArrayList<ProductInfo>();
        List<Category> categories = categoryClient.getAll();
        Map<Long, String> categoryMap = categories.stream().
                collect(Collectors.toMap(Category::getId, Category::getName));
        productList.stream().forEach(product -> {
            String imageUrl = product.getImages().split("\\$")[0];
            Float ar = ImageUtil.calcAr(imageUrl);
            productInfoList.add(new ProductInfo().setImage(new ImageInfo().setUrl(imageUrl).setAr(ar))
                    .setName(product.getName())
                    .setPrice(product.getPrice())
                    .setCategoryName(categoryMap.get(product.getCategoryId()))
                    .setProductId(product.getId()));
        });

        if (productInfoList != null && !productInfoList.isEmpty()) {
            lastId = productInfoList.get(productInfoList.size() - 1).getProductId();
        }

        //编码wp
        Wp wp1 = new Wp()
                .setLastId(lastId)
                .setPage(page)
                .setKeyword(keyword);
        //序列化
        String wpJson = JSON.toJSONString(wp1);
        //Base64编码
        byte[] encode = Base64.getEncoder().encode(wpJson.getBytes(StandardCharsets.UTF_8));
        String wpStr = new String(encode, StandardCharsets.UTF_8);

        ProductListVo productListVo = new ProductListVo();
        productListVo.setList(productInfoList);
        productListVo.setIsEnd(isEnd);
        productListVo.setWp(wpStr);
        return new Response(1001, productListVo);
    }

    @RequestMapping("/product/info")
    @ResponseBody
    public Response productInfo(@VerifiedUser User loginUser,
                                @RequestParam(name = "productId") Long productId) {
        if (BaseUtil.isEmpty(loginUser)) {
            log.warn("User not logged in.");
            return new Response(1002);
        }

        Product product = productClient.getById(productId);
        ProductVo productVo = new ProductVo();
        if (null != product) {
            Category category = categoryClient.getById(product.getCategoryId());
            if (null != category) {
                productVo.setImages(Arrays.stream(product.getImages().split("\\$")).toList());
                productVo.setName(product.getName());
                productVo.setSaleAmount(Integer.valueOf(0));// 假设销售量为0
                productVo.setPrice(product.getPrice());
                productVo.setSummary(product.getSummary());
                productVo.setCategoryName(category.getName());
                productVo.setCategoryImage(category.getImage());
            } else {
                log.error("Category not found(categoryId = " + product.getCategoryId() + ").");
                return new Response(3001);
            }
            //根据产品id查找关系（未删除的）
            List<ProductTagRelation> relationList = productTagRelationClient.getByProductId(productId);
            if (BaseUtil.isEmpty(relationList)) {
                log.error("No tags found for this product id:{}", productId);
                return new Response(3010);
            }
            List<Long> tagIdsList = relationList.stream()
                    .map(ProductTagRelation::getTagId)
                    .toList();
            //批量查询tag
            List<Tag> tagList = tagClient.getByIds(tagIdsList);
            if (BaseUtil.isEmpty(tagList)) {
                log.error("No tags found for this product id:{}", productId);
                return new Response(3010);
            }
            //将标签名收集成一个集合
            List<String> tags = tagList.stream()
                    .map(Tag::getName)
                    .toList();
            productVo.setTags(tags);
        } else {
            log.error("Can't find product id:{}", productId);
            return new Response(3002);
        }
        return new Response(1001, productVo);
    }

}
