package com.beat.mall.module.product.controller;

import com.beat.mall.common.entity.product.ProductCountStats;
import com.beat.mall.module.product.service.ProductCountStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/feign/status")
@RestController
public class ProductCountStatsController {
    @Autowired
    private ProductCountStatsService productCountStatsService;

    @RequestMapping("/info")
    public ProductCountStats getById(@RequestParam("id") Long id) {
        return productCountStatsService.getById(id);
    }

    @RequestMapping("/detail")
    public ProductCountStats extractById(@RequestParam("id") Long id) {
        return productCountStatsService.extractById(id);
    }

    @PutMapping("/update")
    public Long update(@RequestBody ProductCountStats entity) {
        return productCountStatsService.update(entity);
    }

    @PostMapping("/create")
    public Long insert(@RequestBody ProductCountStats entity) {
        return productCountStatsService.insert(entity);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id) {
        return productCountStatsService.delete(id);
    }

    @RequestMapping("/list")
    public List<ProductCountStats> getAll() {
        return productCountStatsService.getAll();
    }

    @RequestMapping("/count")
    public ProductCountStats getProductCount() {
        return productCountStatsService.getProductCount();
    }
}
