package com.beat.mall.module.sms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("sms_notify")
public class SmsNotify {

    @TableId(type = IdType.AUTO, value = "id")
    private Long id;
    private String phone;
    private String content;
    private String result;
    private String bizId;
    private Integer createTime;
    private Integer updateTime;
    private Integer isDeleted;

}