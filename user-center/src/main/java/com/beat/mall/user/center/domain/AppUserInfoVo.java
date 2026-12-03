package com.beat.mall.user.center.domain;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class AppUserInfoVo {
    private Long userId;
    private String name;
    private Integer gender;
    private String phone;
    private String avatar;
}
