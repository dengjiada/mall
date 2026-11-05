package com.beat.mall.console.controller.product;

import com.beat.mall.console.annotations.VerifiedUser;
import com.beat.mall.console.domain.product.ProductCountStatsVO;
import com.beat.mall.module.product.entity.ProductCountStats;
import com.beat.mall.module.product.service.ProductCountStatsService;
import com.beat.mall.module.user.entity.User;
import com.beat.mall.utils.BaseUtil;
import com.beat.mall.utils.Response;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class ProductCountStatsController {

    @Resource
    private ProductCountStatsService service;

    @RequestMapping("/product/count")
    public Response getProductCount(@VerifiedUser User loginUser) {
        if (BaseUtil.isEmpty(loginUser)) {
            log.warn("User not logged in.");
            return new Response(1002);
        }

        ProductCountStats productCountStats = service.getProductCount();
        if (productCountStats == null) {
            return new Response<>(3012);
        }
        ProductCountStatsVO productCountStatsVO = new ProductCountStatsVO()
                .setYear(productCountStats.getYear())
                .setMonth(productCountStats.getMonth())
                .setDay(productCountStats.getDay())
                .setTotalCount(productCountStats.getTotalCount());
        return new Response<>(1001, productCountStatsVO);
    }
}