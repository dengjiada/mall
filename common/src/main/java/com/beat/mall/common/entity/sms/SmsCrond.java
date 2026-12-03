package com.beat.mall.common.entity.sms;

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
@TableName("sms_crond")
public class SmsCrond {

    @TableId(type = IdType.AUTO, value = "id")
    private Long id;
    private String phone;
    private String content;
    private Integer status;
    private Integer createTime;
    private Integer updateTime;
    private Integer isDeleted;

}