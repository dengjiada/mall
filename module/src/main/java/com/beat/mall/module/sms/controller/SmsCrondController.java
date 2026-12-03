package com.beat.mall.module.sms.controller;

import com.beat.mall.common.entity.sms.SmsCrond;
import com.beat.mall.module.sms.service.SmsCrondService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/smsCrond")
public class SmsCrondController {
    @Autowired
    private SmsCrondService smsCrondService;

    @RequestMapping("/info")
    public SmsCrond getById(@RequestParam("id") Long id) {
        return smsCrondService.getById(id);
    }

    @RequestMapping("/detail")
    public SmsCrond extractById(@RequestParam("id") Long id) {
        return smsCrondService.extractById(id);
    }

    @PutMapping("/update")
    public Long update(@RequestBody SmsCrond entity) {
        return smsCrondService.update(entity);
    }

    @RequestMapping("/create")
    public Long insert(@RequestParam("phone") String phone) {
        return smsCrondService.insert(phone);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id) {
        return smsCrondService.delete(id);
    }

    @RequestMapping("/list")
    public List<SmsCrond> getAll() {
        return smsCrondService.getAll();
    }

    @RequestMapping("/status")
    public SmsCrond getByStatus(@RequestParam("status") int status) {
        return smsCrondService.getByStatus(status);
    }
}
