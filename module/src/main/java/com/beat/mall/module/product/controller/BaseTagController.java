package com.beat.mall.module.product.controller;

import com.beat.mall.module.product.service.BaseTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feign/tag")
public class BaseTagController {
    @Autowired
    private BaseTagService baseTagService;

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id){
        return baseTagService.delete(id);
    }
}
