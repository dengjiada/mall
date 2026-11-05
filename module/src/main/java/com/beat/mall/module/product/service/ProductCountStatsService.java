package com.beat.mall.module.product.service;

import com.beat.mall.module.product.entity.ProductCountStats;
import com.beat.mall.module.product.mapper.ProductCountStatsMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
public class ProductCountStatsService {

    @Resource
    private ProductCountStatsMapper mapper;

    public ProductCountStats getById(Long id) {
        ProductCountStats entity = mapper.getById(id);
        if (entity == null) {
            throw new RuntimeException("ProductCountStats不存在: " + id);
        }
        return entity;
    }

    public ProductCountStats extractById(Long id) {
        return mapper.extractById(id);
    }

    public Long update(ProductCountStats entity) {
        int time = (int) (System.currentTimeMillis() / 1000);
        entity.setUpdateTime(time);
        mapper.update(entity);
        return entity.getId();
    }

    public Long insert(ProductCountStats entity) {
        int time = (int) (System.currentTimeMillis() / 1000);
        entity.setCreateTime(time);
        entity.setUpdateTime(time);
        mapper.insert(entity);
        return entity.getId();
    }

    public int delete(Long id) {
        int time = (int) (System.currentTimeMillis() / 1000);
        return mapper.delete(id, time);
    }

    public List<ProductCountStats> getAll() {
        return mapper.getAll();
    }

    //获取当年 当月 当日 的前一天 的商品总数
    public ProductCountStats getProductCount() {
        //获取 当前年份 月份 日期 的前一天
        LocalDate yesterday = LocalDate.now().minusDays(1);
        String[] split = yesterday.toString().split("-");
        String year = split[0];
        String month = split[1];
        String day = split[2];

        return mapper.getProductCountByYearAndMonthAndDay(year,month,day);
    }
}