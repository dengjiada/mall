package com.beat.mall.common.utils;

import java.util.HashMap;
import java.util.Map;

public class ResponseCode {
    private static final Map<Integer, String> statusMap = new HashMap<Integer, String>();

    static {
        statusMap.put(1001, "OK");
        statusMap.put(1002, "没有登录哦~");
        statusMap.put(1003, "该用户已登录");
        statusMap.put(1004, "该用户已注册");
        statusMap.put(1010, "账号密码不匹配或账号不存在");

        //create user and forget password
        statusMap.put(2014, "账号尚未注册");

        //console error
        //product error
        statusMap.put(3001, "未查询到分类ID");
        statusMap.put(3002, "未查询到产品ID");
        statusMap.put(3003, "新增分类失败");
        statusMap.put(3004, "修改分类失败");
        statusMap.put(3005, "删除分类失败");
        statusMap.put(3006, "新增产品失败");
        statusMap.put(3007, "修改产品失败");
        statusMap.put(3008, "删除产品失败");
        statusMap.put(3009, "删除标签失败");
        statusMap.put(3010, "未查询到当前产品的标签");
        statusMap.put(3011, "当前类目下有未被删除的子类目，不能进行删除操作");
        statusMap.put(3012, "当天无统计数据");
        statusMap.put(3051, "产品必填信息不能为空");
        statusMap.put(3052, "产品ID不正确");

        statusMap.put(4003, "没有权限");
        statusMap.put(4004, "链接超时");
    }

    public static String getMsg(Integer code) {
        return statusMap.get(code);
    }
}