package com.beat.mall.module.misc.controller;

import com.beat.mall.common.entity.misc.File;
import com.beat.mall.module.misc.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/file")
public class FileController {
    @Autowired
    private FileService fileService;

    @RequestMapping("/info")
    public File getById(@RequestParam("id") Long id) {
        return fileService.getById(id);
    }

    @RequestMapping("/detail")
    public File extractById(@RequestParam("id") Long id) {
        return fileService.extractById(id);
    }

    @RequestMapping("/list")
    public List<File> getAll() {
        return fileService.getAll();
    }

    @PostMapping("/create")
    public Long insert(@RequestBody File entity) {
        return fileService.insert(entity);
    }

    @PutMapping("/update")
    public Long update(@RequestBody File entity) {
        return fileService.update(entity);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id) {
        return fileService.delete(id);
    }
}
