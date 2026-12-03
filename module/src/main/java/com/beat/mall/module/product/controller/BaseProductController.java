package com.beat.mall.module.product.controller;

import com.beat.mall.module.product.service.BaseProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/feign/product")
public class BaseProductController {
    @Autowired
    private BaseProductService baseProductService;

    @RequestMapping("/search")
    public Map<String, List<Long>> resolveSearchIds(
            @RequestParam(name = "categoryName", required = false) String categoryName,
            @RequestParam(name = "tagName", required = false) String tagName) {
        return baseProductService.resolveSearchIds(categoryName, tagName);
    }

    @RequestMapping("/edit")
    public Long edit(@RequestParam(value = "productId", required = false) Long productId,
                     @RequestParam("categoryId") Long categoryId,
                     @RequestParam("images") String images,
                     @RequestParam("name") String name,
                     @RequestParam("price") Float price,
                     @RequestParam("summary") String summary,
                     @RequestParam("tags") String tags) {
        return baseProductService.edit(productId, categoryId, images, name, price, summary, tags);
    }
}
