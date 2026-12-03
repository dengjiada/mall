package com.beat.mall.console.controller.product;

import com.beat.mall.common.entity.product.Tag;
import com.beat.mall.common.utils.Response;
import com.beat.mall.console.feign.product.BaseTagClient;
import com.beat.mall.console.feign.product.TagClient;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/tag")
public class TagController {

    @Resource
    private TagClient tagClient;

    @Autowired
    private BaseTagClient baseTagClient;

    /**
     * 详情接口
     */
    @RequestMapping("/info")
    public Tag getDetail(@RequestParam(name = "id") Long id) {
        return tagClient.getById(id);
    }

    /**
     * 列表接口
     */
    @RequestMapping("/list")
    public List<Tag> getAll() {
        return tagClient.getAll();
    }

    /**
     * 新增接口
     */
    @PostMapping("/create")
    public void create(@RequestBody Tag entity) {
        tagClient.insert(entity);
    }

    /**
     * 更新接口
     */
    @PutMapping("/update")
    public void update(@RequestBody Tag entity) {
        tagClient.update(entity);
    }

    /**
     * 删除接口
     */
    @DeleteMapping("/{id}")
    public Response delete(@PathVariable Long id) {
        try {
            baseTagClient.delete(id);
            return new Response(1001);
        } catch (Exception e) {
            log.error("Delete tag fail.", e);
            return new Response(3009);
        }
    }

}