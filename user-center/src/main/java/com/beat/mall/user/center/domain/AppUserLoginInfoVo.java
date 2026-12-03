package com.beat.mall.user.center.domain;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class AppUserLoginInfoVo {
    private AppUserInfoVo userInfo;
    private String sign;
}
