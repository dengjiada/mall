package com.beat.mall.module.product.controller;

import com.beat.mall.common.entity.product.Product;
import com.beat.mall.module.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @RequestMapping("/info")
    public Product getById(@RequestParam("id") Long id) {
        return productService.getById(id);
    }

    @RequestMapping("/detail")
    public Product extractById(@RequestParam("id") Long id) {
        return productService.extractById(id);
    }

    @PutMapping("/update")
    public int update(@RequestBody Product product) {
        return productService.update(product);
    }

    @PostMapping("/create")
    public int insert(@RequestBody Product product) {
        return productService.insert(product);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("productId") Long productId) {
        return productService.delete(productId);
    }

    @RequestMapping("/list")
    public List<Product> getAll() {
        return productService.getAll();
    }

    @RequestMapping("/page/console")
    public List<Product> pageForConsole(@RequestParam(name = "page") int page,
                                        @RequestParam(name = "pageSize") int pageSize,
                                        @RequestParam(name = "productName", required = false) String productName,
                                        @RequestParam(name = "categoryIds", required = false) List<Long> categoryIds,
                                        @RequestParam(name = "productIds", required = false) List<Long> productIds) {
        return productService.pageForConsole(page, pageSize, productName, categoryIds, productIds);
    }

    @RequestMapping("/count/console")
    public Integer countForConsole(@RequestParam(name = "productName", required = false) String productName,
                                   @RequestParam(name = "categoryIds", required = false) List<Long> categoryIds,
                                   @RequestParam(name = "productIds", required = false) List<Long> productIds) {
        return productService.countForConsole(productName, categoryIds, productIds);
    }

    @RequestMapping("/delete/cid")
    public int deleteByCategoryId(@RequestParam("categoryId") Long categoryId) {
        return productService.deleteByCategoryId(categoryId);
    }

    @RequestMapping("/page/app")
    public List<Product> pageForApp(@RequestParam(name = "lastId", required = false) Long lastId,
                                    @RequestParam(name = "page") int page,
                                    @RequestParam(name = "pageSize") int pageSize,
                                    @RequestParam(name = "keyword", required = false) String keyword) {
        return productService.pageForApp(lastId, page, pageSize, keyword);
    }

    @PostMapping("/insert/batch")
    public void insertBatch(@RequestBody List<Product> products) {
        productService.insertBatch(products);
    }

    @RequestMapping("/ids")
    public List<Product> getByIds(@RequestParam("productIds") List<Long> productIds) {
        return productService.getByIds(productIds);
    }
}
