package com.beat.mall.console.feign.product;

import com.beat.mall.common.entity.product.ProductTagRelation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "productTagRelationClient", path = "/feign/relation")
public interface ProductTagRelationClient {
    @RequestMapping("/info")
    ProductTagRelation getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    ProductTagRelation extractById(@RequestParam("id") Long id);

    @PutMapping("/update")
    Long update(@RequestBody ProductTagRelation entity);

    @PostMapping("/create")
    Long insert(@RequestBody ProductTagRelation entity);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<ProductTagRelation> getAll();

    @RequestMapping("/list/pid")
    List<ProductTagRelation> getByProductId(@RequestParam("productId") Long productId);
}
