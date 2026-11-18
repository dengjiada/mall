package com.beat.mall.module.sms.service;

import com.beat.mall.annotations.DS;
import com.beat.mall.module.sms.entity.SmsCrond;
import com.beat.mall.module.sms.mapper.SmsCrondMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SmsCrondService {

    @Resource
    private SmsCrondMapper mapper;

    private static final String TEMPLATE_CODE = "100001";

    @DS("slave")
    public SmsCrond getById(Long id) {
        SmsCrond entity = mapper.getById(id);
        if (entity == null) {
            throw new RuntimeException("SmsCrond不存在: " + id);
        }
        return entity;
    }

    @DS("slave")
    public SmsCrond extractById(Long id) {
        return mapper.extractById(id);
    }

    public Long update(SmsCrond entity) {
        int time = (int) (System.currentTimeMillis() / 1000);
        entity.setUpdateTime(time);
        mapper.update(entity);
        return entity.getId();
    }

    public Long insert(String phone) {
        SmsCrond entity = new SmsCrond();
        int time = (int) (System.currentTimeMillis() / 1000);
        entity.setCreateTime(time);
        entity.setUpdateTime(time);
        entity.setContent("模板:" + TEMPLATE_CODE + ", 参数: ##code##");
        entity.setPhone(phone);
        entity.setStatus(0);
        entity.setIsDeleted(0);
        mapper.insert(entity);
        return entity.getId();
    }

    public int delete(Long id) {
        int time = (int) (System.currentTimeMillis() / 1000);
        return mapper.delete(id, time);
    }

    @DS("slave")
    public List<SmsCrond> getAll() {
        return mapper.getAll();
    }

    @DS("slave")
    public SmsCrond getByStatus(int status) {
        return mapper.getByStatus(status);
    }
}