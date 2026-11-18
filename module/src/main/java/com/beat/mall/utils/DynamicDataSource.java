package com.beat.mall.utils;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class DynamicDataSource extends AbstractRoutingDataSource {
    @Override
    protected Object determineCurrentLookupKey() {
        // 返回当前线程要使用的数据源 key (master 或 slave)
        return DataSourceContextHolder.getDataSource();
    }
}