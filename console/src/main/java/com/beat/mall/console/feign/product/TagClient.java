package com.beat.mall.console.feign.product;

import com.beat.mall.common.entity.product.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "tagClient", path = "/feign/tag")
public interface TagClient {
    @RequestMapping("/info")
    Tag getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    Tag extractById(@RequestParam("id") Long id);

    @PutMapping("/update")
    Long update(@RequestBody Tag entity);

    @PostMapping("/create")
    Long insert(@RequestBody Tag entity);

    @RequestMapping("/deleteSelf")
    int delete(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<Tag> getAll();

    @RequestMapping("/ids")
    List<Tag> getByIds(@RequestParam("tagIdsList") List<Long> tagIdsList);
}
