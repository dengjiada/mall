package com.beat.mall.console.feign.misc;

import com.beat.mall.common.entity.misc.File;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "fileClient", path = "/feign/file")
public interface FileClient {
    @RequestMapping("/info")
    File getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    File extractById(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<File> getAll();

    @PostMapping("/create")
    Long insert(@RequestBody File entity);

    @PutMapping("/update")
    Long update(@RequestBody File entity);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);
}
