package com.beat.mall.user.center.controller;

import com.alibaba.fastjson.JSON;
import com.beat.mall.common.entity.user.User;
import com.beat.mall.common.utils.*;
import com.beat.mall.user.center.annotations.VerifiedUser;
import com.beat.mall.user.center.domain.AppUserInfoVo;
import com.beat.mall.user.center.domain.AppUserLoginInfoVo;
import com.beat.mall.user.center.domain.ConsoleUserInfoVo;
import com.beat.mall.user.center.enums.AuthType;
import com.beat.mall.user.center.feign.UserClient;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@RestController
@Slf4j
public class UserController {
    @Autowired
    private UserClient userClient;

    @RequestMapping("/user/login/app")
    public Response loginApp(@VerifiedUser(AuthType.APP) User loginUser,
                             @RequestParam(name = "phone") String phone,
                             @RequestParam(name = "password") String password) {
        if (!BaseUtil.isEmpty(loginUser)) {
            return new Response(1003);
        }

        //合法用户直接登录
        boolean result = userClient.login(phone, password);
        if (!result) {
            return new Response(4004);
        }
        User user = userClient.getByPhone(phone);

        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes()))
                .getRequest();
        userClient.refreshUserLoginContext(user.getId(), IpUtil.getIpAddress(request), BaseUtil.currentSeconds());

        AppUserInfoVo userInfo = new AppUserInfoVo();
        userInfo.setGender(user.getGender());
        userInfo.setName(user.getUsername());
        userInfo.setPhone(user.getPhone());
        userInfo.setAvatar(user.getAvatar());
        userInfo.setUserId(user.getId());

        AppUserLoginInfoVo loginInfo = new AppUserLoginInfoVo();
        loginInfo.setSign(SignUtil.makeSign(user.getId()));

        loginInfo.setUserInfo(userInfo);
        return new Response(1001, loginInfo);
    }

    @RequestMapping("/user/register/app")
    public Response registerApp(@VerifiedUser(AuthType.APP) User loginUser,
                                @RequestParam(name = "phone") String phone,
                                @RequestParam(name = "gender") Integer gender,
                                @RequestParam(name = "avatar", required = false) String avatar,
                                @RequestParam(name = "name") String name,
                                @RequestParam(name = "password") String password,
                                @RequestParam(name = "country", required = false) String country,
                                @RequestParam(name = "province", required = false) String province,
                                @RequestParam(name = "city", required = false) String city) {
        if (!BaseUtil.isEmpty(loginUser)) {
            return new Response(1004);
        }

        //考虑用户已经注册了
        //即phone存在
        //直接按照登录处理，返回sign
        User user = userClient.extractByPhone(phone, "86");
        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes()))
                .getRequest();
        Long newUserId;
        if (!BaseUtil.isEmpty(user)) {
            //如果用户被禁止登录
            if (user.getIsDeleted().equals(1) || user.getIsBan().equals(1)) {
                return new Response(1010);
            }
            newUserId = user.getId();
            userClient.refreshUserLoginContext(user.getId(), IpUtil.getIpAddress(request),
                    BaseUtil.currentSeconds());
        } else {
            //注册新用户
            if (!UserDefine.isGender(gender)) {
                return new Response(2014);
            }
            try {
                newUserId = userClient.registerUser(name, phone, gender, avatar, password, country,
                        province, city, IpUtil.getIpAddress(request));
            } catch (Exception exception) {
                return new Response(4004);
            }

        }
        user = userClient.getById(newUserId);

        AppUserInfoVo userInfo = new AppUserInfoVo();
        userInfo.setGender(user.getGender());
        userInfo.setName(user.getUsername());
        userInfo.setPhone(user.getPhone());
        userInfo.setAvatar(user.getAvatar());
        userInfo.setUserId(user.getId());

        AppUserLoginInfoVo loginInfo = new AppUserLoginInfoVo();
        loginInfo.setSign(SignUtil.makeSign(user.getId()));

        loginInfo.setUserInfo(userInfo);
        return new Response(1001, loginInfo);
    }

    @RequestMapping("/user/login/web")
    public Response loginWeb(@VerifiedUser(AuthType.CONSOLE) User loginUser,
                             HttpSession httpSession,
                             @RequestParam(name = "phone") String phone,
                             @RequestParam(name = "password") String password,
                             @RequestParam(name = "remember") boolean remember) {
        if (!BaseUtil.isEmpty(loginUser)) {
            return new Response(1003);
        }

        boolean result;
        if (remember) {
            result = userClient.login(phone, password);
        } else {
            result = userClient.login(phone, "86", password, false,
                    false, 0);
        }
        if (!result) {
            return new Response(1010);
        }

        User user = userClient.getByPhone(phone);
        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes()))
                .getRequest();
        userClient.refreshUserLoginContext(user.getId(), IpUtil.getIpAddress(request), BaseUtil.currentSeconds());

        ConsoleUserInfoVo userInfo = new ConsoleUserInfoVo();
        userInfo.setUserGender(user.getGender());
        userInfo.setUserName(user.getUsername());
        userInfo.setUserPhone(user.getPhone());
        userInfo.setUserAvatar(user.getAvatar());

        // 写session
        httpSession.setAttribute(SpringUtil.getProperty("application.session.key"), JSON.toJSONString(user));

        return new Response(1001, userInfo);
    }
}
