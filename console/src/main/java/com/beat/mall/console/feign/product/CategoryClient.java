package com.beat.mall.console.feign.product;

import com.beat.mall.common.entity.product.Category;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "categoryClient", path = "/feign/category")
public interface CategoryClient {
    @RequestMapping("/info")
    Category getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    Category extractById(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<Category> getAll();

    @PostMapping("/create")
    Long insert(@RequestBody Category entity);

    @PutMapping("/update")
    Long update(@RequestBody Category entity);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);

    @RequestMapping("/children")
    List<Category> getChildrenByParentId(@RequestParam("parentId") Long parentId);
}
