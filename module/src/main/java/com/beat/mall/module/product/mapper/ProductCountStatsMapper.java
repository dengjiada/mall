package com.beat.mall.module.product.mapper;

import com.beat.mall.module.product.entity.ProductCountStats;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ProductCountStatsMapper {

    @Select("SELECT * FROM product_count_stats WHERE id = #{id} AND is_deleted = 0")
    ProductCountStats getById(@Param("id") Long id);

    @Select("SELECT * FROM product_count_stats WHERE id = #{id}")
    ProductCountStats extractById(@Param("id") Long id);

    int update(ProductCountStats entity);

    int insert(ProductCountStats entity);

    @Update("UPDATE product_count_stats SET is_deleted = 1, update_time = #{time} WHERE id = #{id}")
    int delete(@Param("id") Long id, @Param("time") int time);

    @Select("SELECT * FROM product_count_stats WHERE is_deleted = 0")
    List<ProductCountStats> getAll();

    @Select("select * from product_count_stats where is_deleted = 0 and `year` = #{year} and `month` = #{month} and `day` = #{day}")
    ProductCountStats getProductCountByYearAndMonthAndDay(@Param("year") String year, @Param("month") String month, @Param("day") String day);
}