package com.beat.mall.user.center.domain;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ConsoleUserInfoVo {
    private String userName;
    private Integer userGender;
    private String userPhone;
    private String userAvatar;
}
