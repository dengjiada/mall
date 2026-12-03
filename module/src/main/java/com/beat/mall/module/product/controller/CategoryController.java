package com.beat.mall.module.product.controller;

import com.beat.mall.common.entity.product.Category;
import com.beat.mall.module.product.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @RequestMapping("/info")
    public Category getById(@RequestParam("id") Long id) {
        return categoryService.getById(id);
    }

    @RequestMapping("/detail")
    public Category extractById(@RequestParam("id") Long id) {
        return categoryService.extractById(id);
    }

    @RequestMapping("/list")
    public List<Category> getAll() {
        return categoryService.getAll();
    }

    @PostMapping("/create")
    public Long insert(@RequestBody Category entity) {
        return categoryService.insert(entity);
    }

    @PutMapping("/update")
    public Long update(@RequestBody Category entity) {
        return categoryService.update(entity);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id) {
        return categoryService.delete(id);
    }

    @RequestMapping("/children")
    public List<Category> getChildrenByParentId(@RequestParam("parentId") Long parentId) {
        return categoryService.getChildrenByParentId(parentId);
    }
}
