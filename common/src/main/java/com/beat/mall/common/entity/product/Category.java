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
@TableName("category")
public class Category {

    @TableId(type = IdType.AUTO, value = "id")
    private Long id;
    private Long parentId;
    private String name;
    private String image;
    private Integer createTime;
    private Integer updateTime;
    private Byte isDeleted;

}