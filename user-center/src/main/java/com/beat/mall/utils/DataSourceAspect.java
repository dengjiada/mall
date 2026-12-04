package com.beat.mall.utils;

import com.beat.mall.user.center.annotations.DS;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class DataSourceAspect {
    @Around("@annotation(com.beat.mall.user.center.annotations.DS)")
    public Object Around(ProceedingJoinPoint point) throws Throwable {
        MethodSignature signature = (MethodSignature) point.getSignature();
        // 获取方法上的 @DS 注解
        DS ds = signature.getMethod().getAnnotation(DS.class);

        if (ds != null) {
            //切换数据源
            DataSourceContextHolder.setDataSource(ds.value());
        }

        try {
            return point.proceed();
        } finally {
            //执行完毕，清理ThreadLocal
            DataSourceContextHolder.clear();
        }
    }
}