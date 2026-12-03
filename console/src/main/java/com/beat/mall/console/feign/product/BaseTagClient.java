package com.beat.mall.console.feign.product;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "module", contextId = "baseTagClient", path = "/feign/tag")
public interface BaseTagClient {
    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);
}
