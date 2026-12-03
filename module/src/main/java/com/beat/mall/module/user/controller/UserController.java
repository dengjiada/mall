package com.beat.mall.module.user.controller;

import com.beat.mall.common.entity.user.User;
import com.beat.mall.module.user.service.BaseUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@RestController
@RequestMapping("/feign/user")
public class UserController {
    @Autowired
    private BaseUserService baseUserService;

    @RequestMapping("/info")
    public User getById(@RequestParam("id") Long id) {
        return baseUserService.getById(id);
    }

    @PutMapping("/update")
    public int update(@RequestBody User entity) {
        return baseUserService.update(entity);
    }

    @PostMapping("/create")
    public Long insert(@RequestBody User entity) {
        return baseUserService.insert(entity);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") BigInteger id) {
        return baseUserService.delete(id);
    }

    @RequestMapping("/ids")
    public List<User> getByIds(@RequestParam("idList") List<Long> idList) {
        return baseUserService.getByIds(idList);
    }

    @RequestMapping("/info/phone1")
    public User getByPhone(@RequestParam("phone") String phone, @RequestParam("countryCode") String countryCode) {
        return baseUserService.getByPhone(phone, countryCode);
    }

    @RequestMapping("/info/phone2")
    public User getByPhone(@RequestParam("phone") String phone) {
        return baseUserService.getByPhone(phone);
    }

    @RequestMapping("/detail/phone")
    public User extractByPhone(@RequestParam("phone") String phone, @RequestParam("countryCode") String countryCode) {
        return baseUserService.extractByPhone(phone, countryCode);
    }

    @RequestMapping("/refresh")
    public void refreshUserLoginContext(@RequestParam("id") Long id,
                                        @RequestParam("ip") String ip,
                                        @RequestParam("time") int time) {
        baseUserService.refreshUserLoginContext(id, ip, time);
    }

    @RequestMapping("/register")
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

    @RequestMapping("/login1")
    public boolean login(@RequestParam(name = "phone") String phone,
                         @RequestParam(name = "countryCode") String countryCode,
                         @RequestParam(name = "password") String password,
                         @RequestParam(name = "noPasswd") boolean noPasswd,
                         @RequestParam(name = "remember") boolean remember,
                         @RequestParam(name = "lifeTime") int lifeTime) {
        return baseUserService.login(phone, countryCode, password, noPasswd, remember, lifeTime);
    }

    @RequestMapping("/login2")
    public boolean login(@RequestParam(name = "phone") String phone,
                         @RequestParam(name = "password") String password) {
        return baseUserService.login(phone, password);
    }
}
