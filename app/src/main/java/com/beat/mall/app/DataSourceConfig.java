package com.beat.mall.app;

import com.alibaba.druid.pool.DruidDataSource;
import com.beat.mall.utils.DynamicDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class DataSourceConfig {

    //绑定master数据源
    @Bean
    @ConfigurationProperties(prefix = "master.datasource")
    public DataSource masterDataSource(){
        return new DruidDataSource();
    }

    //绑定slave数据源
    @Bean
    @ConfigurationProperties(prefix = "slave.datasource")
    public DataSource slaveDataSource(){
        return new DruidDataSource();
    }

    @Bean
    @Primary
    public DataSource dynamicDataSource(
            @Qualifier("masterDataSource") DataSource masterDataSource,
            @Qualifier("slaveDataSource") DataSource slaveDataSource
    ){
        //创建动态数据源对象
        DynamicDataSource dynamicDataSource = new DynamicDataSource();
        //设置默认数据源：如果没有指定slave，就用master（写操作默认走主库）
        dynamicDataSource.setDefaultTargetDataSource(masterDataSource);

        //两个数据源
        Map<Object,Object> targetDataSources=new HashMap<>();
        targetDataSources.put("master",masterDataSource);
        targetDataSources.put("slave",slaveDataSource);

        //将两个数据源放进动态数据源对象中
        dynamicDataSource.setTargetDataSources(targetDataSources);

        return dynamicDataSource;
    }
}