package com.beat.mall.module.product.service;

import com.alibaba.fastjson.JSON;
import com.beat.mall.annotations.DS;
import com.beat.mall.module.product.entity.Product;
import com.beat.mall.module.product.mapper.ProductMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ProductService {

    @Autowired
    private CategoryService categoryService;

    @Resource
    private ProductMapper productMapper;

    @Autowired
    private JedisPool jedisPool;

    @DS("slave")
    public Product getById(Long id) {
        return productMapper.getById(id);
    }

    @DS("slave")
    public Product extractById(Long id) {
        return productMapper.extractById(id);
    }

    public int update(Product product) {
        int update = productMapper.update(product);
        deleteCache();
        return update;
    }

    public int insert(Product product) {
        int insert = productMapper.insert(product);
        deleteCache();
        return insert;
    }

    public int delete(Long productId) {
        int delete = productMapper.delete(productId, (int) (System.currentTimeMillis() / 1000));
        deleteCache();
        return delete;
    }

    @DS("slave")
    public List<Product> getAll() {
        return productMapper.getAll();
    }

    //分页按条件查询产品
    @DS("slave")
    public List<Product> pageForConsole(int page, int pageSize, String productName, List<Long> categoryIds, List<Long> productIds) {
        int offset = (page - 1) * pageSize;
        return productMapper.selectPageForConsole(offset, pageSize, productName, categoryIds, productIds);
    }

    //查询符合条件总数
    @DS("slave")
    public Integer countForConsole(String productName, List<Long> categoryIds, List<Long> productIds) {
        return productMapper.selectCountForConsole(productName, categoryIds, productIds);
    }

    public int deleteByCategoryId(Long categoryId) {
        int result = productMapper.deleteByCategoryId(categoryId, (int) (System.currentTimeMillis() / 1000));
        deleteCache();
        return result;
    }

    @DS("slave")
    public List<Product> pageForApp(int page, int pageSize, String keyword) {
        //构建缓存
        String cacheKeyword = (keyword == null || keyword.isBlank()) ? "all" : keyword;
        //key的命名例子---mall:list:1:10:all
        String key = "mall:list:" + page + ":" + pageSize + ":" + cacheKeyword;

        try (Jedis jedis = jedisPool.getResource()) {
            //从缓存中查询
            String json = jedis.get(key);

            //缓存命中
            List<Product> productList = null;
            if (json != null) {
                productList = JSON.parseArray(json, Product.class);
                return productList;
            }

            //体验list
//            List<String> list = jedis.lrange(key, 0, -1);
//            if (!list.isEmpty()){
//                for (String s : list) {
//                    productList.add(JSON.parseObject(s,Product.class));
//                }
//                return productList;
//            }

            //缓存未命中
            int offset = (page - 1) * pageSize;
            String categoryIds = null;
            if (null != keyword && !keyword.isBlank()) {
                List<Long> ids = categoryService.getIdsByKeyword(keyword);
                if (null == ids || ids.isEmpty()) {
                    categoryIds = "-1";
                } else {
                    categoryIds = ids.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining(","));
                }
            }
            try {
                productList = productMapper.selectPageForApp(offset, pageSize, keyword, categoryIds);
                //构建缓存
                if (productList != null) {
                    String jsonString = JSON.toJSONString(productList);
                    //如果是空列表，过期时间设为60s，否则为300s
                    int expireTime = productList.isEmpty() ? 60 : 180;
                    jedis.setex(key, expireTime, jsonString);

                    //体验list
//                    jedis.del(key);
//                    for (Product product : productList) {
//                        String jsonString = JSON.toJSONString(product);
//                        jedis.rpush(key,jsonString);
//                    }
//                    jedis.expire(key, 300);
                }
                return productList;
            } catch (Exception e) {
                log.error("Get products fail - page: {}, pageSize: {}, keyword={}", page, pageSize, keyword, e);
                throw new RuntimeException("Get products fail");
            }
        }
    }

    public void insertBatch(List<Product> products) {
        productMapper.insertBatch(products);
        deleteCache();
    }

    //根据产品id批量查询产品
    @DS("slave")
    public List<Product> getByIds(List<Long> productIds) {
        return productMapper.getByIds(productIds);
    }

    //清理缓存
    private void deleteCache() {
        try (Jedis jedis = jedisPool.getResource()) {
            Set<String> keys = jedis.keys("mall:list:*");
            if (keys != null && !keys.isEmpty()) {
                jedis.del(keys.toArray(new String[0]));
            }
        }
    }
}