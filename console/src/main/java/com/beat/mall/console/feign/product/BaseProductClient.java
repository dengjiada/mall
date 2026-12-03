package com.beat.mall.console.feign.product;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(name = "module", contextId = "baseProductClient", path = "/feign/product")
public interface BaseProductClient {
    @RequestMapping("/search")
    Map<String, List<Long>> resolveSearchIds(
            @RequestParam(name = "categoryName", required = false) String categoryName,
            @RequestParam(name = "tagName", required = false) String tagName);

    @RequestMapping("/edit")
    Long edit(@RequestParam(value = "productId", required = false) Long productId,
              @RequestParam("categoryId") Long categoryId,
              @RequestParam("images") String images,
              @RequestParam("name") String name,
              @RequestParam("price") Float price,
              @RequestParam("summary") String summary,
              @RequestParam("tags") String tags);
}
