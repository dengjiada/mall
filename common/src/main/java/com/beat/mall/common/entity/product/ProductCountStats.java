package com.beat.mall.common.entity.product;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("product_count_stats")
public class ProductCountStats {

    @TableId(type = IdType.AUTO, value = "id")
    private Long id;
    private String year;
    private String month;
    private String day;
    private Integer totalCount;
    private Integer createTime;
    private Integer updateTime;
    private Integer isDeleted;

}