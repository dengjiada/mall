package com.beat.mall.module.product.controller;

import com.beat.mall.common.entity.product.Tag;
import com.beat.mall.module.product.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/tag")
public class TagController {
    @Autowired
    private TagService tagService;

    @RequestMapping("/info")
    public Tag getById(@RequestParam("id") Long id) {
        return tagService.getById(id);
    }

    @RequestMapping("/detail")
    public Tag extractById(@RequestParam("id") Long id) {
        return tagService.extractById(id);
    }

    @PutMapping("/update")
    public Long update(@RequestBody Tag entity) {
        return tagService.update(entity);
    }

    @PostMapping("/create")
    public Long insert(@RequestBody Tag entity) {
        return tagService.insert(entity);
    }

    @RequestMapping("/deleteSelf")
    public int delete(@RequestParam("id") Long id) {
        return tagService.delete(id);
    }

    @RequestMapping("/list")
    public List<Tag> getAll() {
        return tagService.getAll();
    }

    @RequestMapping("/ids")
    public List<Tag> getByIds(@RequestParam("tagIdsList") List<Long> tagIdsList) {
        return tagService.getByIds(tagIdsList);
    }
}
