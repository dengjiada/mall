package com.beat.mall.app.feign.product;

import com.beat.mall.common.entity.product.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "productClient", path = "/feign/product")
public interface ProductClient {
    @RequestMapping("/info")
    Product getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    Product extractById(@RequestParam("id") Long id);

    @PutMapping("/update")
    int update(@RequestBody Product product);

    @PostMapping("/create")
    int insert(@RequestBody Product product);

    @RequestMapping("/delete")
    int delete(@RequestParam("productId") Long productId);

    @RequestMapping("/list")
    List<Product> getAll();

    @RequestMapping("/page/console")
    List<Product> pageForConsole(@RequestParam(name = "page") int page,
                                 @RequestParam(name = "pageSize") int pageSize,
                                 @RequestParam(name = "productName", required = false) String productName,
                                 @RequestParam(name = "categoryIds", required = false) List<Long> categoryIds,
                                 @RequestParam(name = "productIds", required = false) List<Long> productIds);

    @RequestMapping("/count/console")
    Integer countForConsole(@RequestParam(name = "productName", required = false) String productName,
                            @RequestParam(name = "categoryIds", required = false) List<Long> categoryIds,
                            @RequestParam(name = "productIds", required = false) List<Long> productIds);

    @RequestMapping("/delete/cid")
    int deleteByCategoryId(@RequestParam("categoryId") Long categoryId);

    @RequestMapping("/page/app")
    List<Product> pageForApp(@RequestParam(name = "lastId", required = false) Long lastId,
                             @RequestParam(name = "page") int page,
                             @RequestParam(name = "pageSize") int pageSize,
                             @RequestParam(name = "keyword", required = false) String keyword);

    @PostMapping("/insert/batch")
    void insertBatch(@RequestBody List<Product> products);

    @RequestMapping("/ids")
    List<Product> getByIds(@RequestParam("productIds") List<Long> productIds);
}
