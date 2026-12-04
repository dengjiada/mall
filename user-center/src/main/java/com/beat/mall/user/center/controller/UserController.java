package com.beat.mall.user.center.controller;

import com.alibaba.fastjson.JSON;
import com.beat.mall.common.entity.user.User;
import com.beat.mall.common.utils.*;
import com.beat.mall.user.center.annotations.VerifiedUser;
import com.beat.mall.user.center.domain.AppUserInfoVo;
import com.beat.mall.user.center.domain.AppUserLoginInfoVo;
import com.beat.mall.user.center.domain.ConsoleUserInfoVo;
import com.beat.mall.user.center.enums.AuthType;
import com.beat.mall.user.center.service.BaseUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.math.BigInteger;
import java.util.List;

@RestController
@Slf4j
public class UserController {
    @Autowired
    private BaseUserService baseUserService;

    @RequestMapping("/user/login/app")
    public Response loginApp(@VerifiedUser(AuthType.APP) User loginUser,
                             @RequestParam(name = "phone") String phone,
                             @RequestParam(name = "password") String password) {
        if (!BaseUtil.isEmpty(loginUser)) {
            return new Response(1003);
        }

        //合法用户直接登录
        boolean result = baseUserService.login(phone, password);
        if (!result) {
            return new Response(4004);
        }
        User user = baseUserService.getByPhone(phone);

        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes()))
                .getRequest();
        baseUserService.refreshUserLoginContext(user.getId(), IpUtil.getIpAddress(request), BaseUtil.currentSeconds());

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
        User user = baseUserService.extractByPhone(phone, "86");
        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes()))
                .getRequest();
        Long newUserId;
        if (!BaseUtil.isEmpty(user)) {
            //如果用户被禁止登录
            if (user.getIsDeleted().equals(1) || user.getIsBan().equals(1)) {
                return new Response(1010);
            }
            newUserId = user.getId();
            baseUserService.refreshUserLoginContext(user.getId(), IpUtil.getIpAddress(request),
                    BaseUtil.currentSeconds());
        } else {
            //注册新用户
            if (!UserDefine.isGender(gender)) {
                return new Response(2014);
            }
            try {
                newUserId = baseUserService.registerUser(name, phone, gender, avatar, password, country,
                        province, city, IpUtil.getIpAddress(request));
            } catch (Exception exception) {
                return new Response(4004);
            }

        }
        user = baseUserService.getByIdFromMaster(newUserId);
        if (user == null) {
            return new Response(4004);
        }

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
            result = baseUserService.login(phone, password);
        } else {
            result = baseUserService.login(phone, "86", password, false,
                    false, 0);
        }
        if (!result) {
            return new Response(1010);
        }

        User user = baseUserService.getByPhone(phone);
        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes()))
                .getRequest();
        baseUserService.refreshUserLoginContext(user.getId(), IpUtil.getIpAddress(request), BaseUtil.currentSeconds());

        ConsoleUserInfoVo userInfo = new ConsoleUserInfoVo();
        userInfo.setUserGender(user.getGender());
        userInfo.setUserName(user.getUsername());
        userInfo.setUserPhone(user.getPhone());
        userInfo.setUserAvatar(user.getAvatar());

        // 写session
        httpSession.setAttribute(SpringUtil.getProperty("application.session.key"), JSON.toJSONString(user));

        return new Response(1001, userInfo);
    }

    @RequestMapping("/user/info")
    public User getById(@RequestParam("id") Long id) {
        return baseUserService.getById(id);
    }

    @PutMapping("/user/update")
    public int update(@RequestBody User entity) {
        return baseUserService.update(entity);
    }

    @PostMapping("/user/create")
    public Long insert(@RequestBody User entity) {
        return baseUserService.insert(entity);
    }

    @RequestMapping("/user/delete")
    public int delete(@RequestParam("id") BigInteger id) {
        return baseUserService.delete(id);
    }

    @RequestMapping("/user/ids")
    public List<User> getByIds(@RequestParam("idList") List<Long> idList) {
        return baseUserService.getByIds(idList);
    }

    @RequestMapping("/user/info/phone1")
    public User getByPhone(@RequestParam("phone") String phone, @RequestParam("countryCode") String countryCode) {
        return baseUserService.getByPhone(phone, countryCode);
    }

    @RequestMapping("/user/info/phone2")
    public User getByPhone(@RequestParam("phone") String phone) {
        return baseUserService.getByPhone(phone);
    }

    @RequestMapping("/user/detail/phone")
    public User extractByPhone(@RequestParam("phone") String phone, @RequestParam("countryCode") String countryCode) {
        return baseUserService.extractByPhone(phone, countryCode);
    }

    @RequestMapping("/user/refresh")
    public void refreshUserLoginContext(@RequestParam("id") Long id,
                                        @RequestParam("ip") String ip,
                                        @RequestParam("time") int time) {
        baseUserService.refreshUserLoginContext(id, ip, time);
    }

    @RequestMapping("/user/register")
    public Long registerUser(@RequestParam(name = "name") String name,
                             @RequestParam(name = "phone") String phone,
                             @RequestParam(name = "gender") Integer gender,
                             @RequestParam(name = "avatar", required = false) String avatar,
                             @RequestParam(name = "password") String password,
                             @RequestParam(name = "country", required = false) String country,
                             @RequestParam(name = "province", required = false) String province,
                             @RequestParam(name = "city", required = false) String city,
                             @RequestParam(name = "ipAddress") String ipAddress) {
        return baseUserService.registerUser(name, phone, gender, avatar, password, country, province, city, ipAddress);
    }

    @RequestMapping("/user/login1")
    public boolean login(@RequestParam(name = "phone") String phone,
                         @RequestParam(name = "countryCode") String countryCode,
                         @RequestParam(name = "password") String password,
                         @RequestParam(name = "noPasswd") boolean noPasswd,
                         @RequestParam(name = "remember") boolean remember,
                         @RequestParam(name = "lifeTime") int lifeTime) {
        return baseUserService.login(phone, countryCode, password, noPasswd, remember, lifeTime);
    }

    @RequestMapping("/user/login2")
    public boolean login(@RequestParam(name = "phone") String phone,
                         @RequestParam(name = "password") String password) {
        return baseUserService.login(phone, password);
    }
}
