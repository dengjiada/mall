package com.beat.mall.console.controller.utils;

import com.beat.mall.module.product.entity.ProductCountStats;
import com.beat.mall.module.product.service.ProductCountStatsService;
import com.beat.mall.module.product.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Slf4j
@Component
public class ProductCountStatsTask {
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductCountStatsService productCountStatsService;

    @Scheduled(cron = "0 0 2 * * *")
    public void productCountStats(){
        // 查询商品总数
        int counts = productService.countForConsole(null, null, null);

        //获取 当前年份 月份 日期 的前一天
        LocalDate yesterday = LocalDate.now().minusDays(1);
        String[] split = yesterday.toString().split("-");
        String year = split[0];
        String month = split[1];
        String day = split[2];

        //封装进entity
        ProductCountStats productCountStats = new ProductCountStats()
                .setYear(year)
                .setMonth(month)
                .setDay(day)
                .setTotalCount(counts)
                .setIsDeleted(0);

        //insert到商品数量统计表
        try {
            productCountStatsService.insert(productCountStats);
        } catch (DuplicateKeyException e) {
            log.error("今日商品数量已统计，无需重复插入");
        }
    }
}
