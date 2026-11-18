package com.beat.mall.module.product.service;

import com.alibaba.fastjson.JSON;
import com.beat.mall.annotations.DS;
import com.beat.mall.module.product.entity.ProductCountStats;
import com.beat.mall.module.product.mapper.ProductCountStatsMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
public class ProductCountStatsService {

    @Resource
    private ProductCountStatsMapper mapper;

    @Autowired
    private JedisPool jedisPool;

    @DS("slave")
    public ProductCountStats getById(Long id) {
        ProductCountStats entity = mapper.getById(id);
        if (entity == null) {
            throw new RuntimeException("ProductCountStats不存在: " + id);
        }
        return entity;
    }

    @DS("slave")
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

    @DS("slave")
    public List<ProductCountStats> getAll() {
        return mapper.getAll();
    }

    //获取当年 当月 当日 的前一天 的商品总数
    @DS("slave")
    public ProductCountStats getProductCount() {
        //获取 当前年份 月份 日期 的前一天
        LocalDate yesterday = LocalDate.now().minusDays(1);
        String[] split = yesterday.toString().split("-");
        String year = split[0];
        String month = split[1];
        String day = split[2];

        //构建key---格式如-- mall:product:count:2026:11:11
        String key = "mall:product:count:" + year + ":" + month + ":" + day;
        try (Jedis jedis = jedisPool.getResource()) {
            String json = jedis.get(key);
            //缓存命中
            if (json != null) {
                //反序列化
                return JSON.parseObject(json, ProductCountStats.class);
            }

            //缓存未命中
            ProductCountStats productCountStats = mapper.getProductCountByYearAndMonthAndDay(year, month, day);
            if (productCountStats != null) {
                //序列化
                String jsonString = JSON.toJSONString(productCountStats);
                //构建缓存
                jedis.setex(key, 180, jsonString);
            } else {
                //防止缓存穿透:存入一个空标记
                jedis.setex(key, 60, "");
            }
            return productCountStats;
        }
    }
}