package com.beat.mall.console.feign.product;

import com.beat.mall.common.entity.product.ProductCountStats;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "productCountStatsClient", path = "/feign/status")
public interface ProductCountStatsClient {
    @RequestMapping("/info")
    ProductCountStats getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    ProductCountStats extractById(@RequestParam("id") Long id);

    @PutMapping("/update")
    Long update(@RequestBody ProductCountStats entity);

    @PostMapping("/create")
    Long insert(@RequestBody ProductCountStats entity);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<ProductCountStats> getAll();

    @RequestMapping("/count")
    ProductCountStats getProductCount();
}
