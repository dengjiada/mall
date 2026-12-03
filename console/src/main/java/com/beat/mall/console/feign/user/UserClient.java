package com.beat.mall.console.feign.user;

import com.beat.mall.common.entity.user.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@FeignClient(name = "module", contextId = "userClient", path = "/feign/user")
public interface UserClient {
    @RequestMapping("/info")
    User getById(@RequestParam("id") Long id);

    @PutMapping("/update")
    int update(@RequestBody User entity);

    @PostMapping("/create")
    Long insert(@RequestBody User entity);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") BigInteger id);

    @RequestMapping("/ids")
    List<User> getByIds(@RequestParam("idList") List<Long> idList);

    @RequestMapping("/info/phone1")
    User getByPhone(@RequestParam("phone") String phone, @RequestParam("countryCode") String countryCode);

    @RequestMapping("/info/phone2")
    User getByPhone(@RequestParam("phone") String phone);

    @RequestMapping("/detail/phone")
    User extractByPhone(@RequestParam("phone") String phone, @RequestParam("countryCode") String countryCode);

    @RequestMapping("/refresh")
    void refreshUserLoginContext(@RequestParam("id") Long id,
                                 @RequestParam("ip") String ip,
                                 @RequestParam("time") int time);

    @RequestMapping("/register")
    Long registerUser(@RequestParam(name = "name") String name,
                      @RequestParam(name = "phone") String phone,
                      @RequestParam(name = "gender") Integer gender,
                      @RequestParam(name = "avatar", required = false) String avatar,
                      @RequestParam(name = "password") String password,
                      @RequestParam(name = "country", required = false) String country,
                      @RequestParam(name = "province", required = false) String province,
                      @RequestParam(name = "city", required = false) String city,
                      @RequestParam(name = "ipAddress") String ipAddress);

    @RequestMapping("/login1")
    boolean login(@RequestParam(name = "phone") String phone,
                  @RequestParam(name = "countryCode") String countryCode,
                  @RequestParam(name = "password") String password,
                  @RequestParam(name = "noPasswd") boolean noPasswd,
                  @RequestParam(name = "remember") boolean remember,
                  @RequestParam(name = "lifeTime") int lifeTime);

    @RequestMapping("/login2")
    boolean login(@RequestParam(name = "phone") String phone,
                  @RequestParam(name = "password") String password);
}
