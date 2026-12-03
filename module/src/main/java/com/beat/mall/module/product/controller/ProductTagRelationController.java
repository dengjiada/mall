package com.beat.mall.module.product.controller;

import com.beat.mall.common.entity.product.ProductTagRelation;
import com.beat.mall.module.product.service.ProductTagRelationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/relation")
public class ProductTagRelationController {
    @Autowired
    private ProductTagRelationService productTagRelationService;

    @RequestMapping("/info")
    public ProductTagRelation getById(@RequestParam("id") Long id) {
        return productTagRelationService.getById(id);
    }

    @RequestMapping("/detail")
    public ProductTagRelation extractById(@RequestParam("id") Long id) {
        return productTagRelationService.extractById(id);
    }

    @PutMapping("/update")
    public Long update(@RequestBody ProductTagRelation entity) {
        return productTagRelationService.update(entity);
    }

    @PostMapping("/create")
    public Long insert(@RequestBody ProductTagRelation entity) {
        return productTagRelationService.insert(entity);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id) {
        return productTagRelationService.delete(id);
    }

    @RequestMapping("/list")
    public List<ProductTagRelation> getAll() {
        return productTagRelationService.getAll();
    }

    @RequestMapping("/list/pid")
    public List<ProductTagRelation> getByProductId(@RequestParam("productId") Long productId) {
        return productTagRelationService.getByProductId(productId);
    }
}
