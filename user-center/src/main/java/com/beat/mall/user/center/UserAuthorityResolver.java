package com.beat.mall.user.center;

import com.alibaba.fastjson.JSON;
import com.beat.mall.common.entity.user.User;
import com.beat.mall.common.utils.BaseUtil;
import com.beat.mall.common.utils.SignUtil;
import com.beat.mall.common.utils.SpringUtil;
import com.beat.mall.user.center.annotations.VerifiedUser;
import com.beat.mall.user.center.enums.AuthType;
import com.beat.mall.user.center.service.BaseUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Slf4j
public class UserAuthorityResolver implements HandlerMethodArgumentResolver {
    @Autowired
    private BaseUserService baseUserService;
    private boolean isCheckAuthority;

    public UserAuthorityResolver(ApplicationArguments appArguments) {
        String[] arguments = appArguments.getSourceArgs();
        if (arguments == null || arguments.length <= 3) {
            isCheckAuthority = true;
            return;
        }
        String isMockUserLogin = arguments[2];
        if (BaseUtil.isEmpty(isMockUserLogin)) {
            isCheckAuthority = true;
        } else {
            isCheckAuthority = Boolean.parseBoolean(isMockUserLogin);
        }
        log.info("Check user authority: {}", Boolean.toString(isCheckAuthority));
    }

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        Class<?> type = parameter.getParameterType();
        return type.isAssignableFrom(User.class) && parameter.hasParameterAnnotation(VerifiedUser.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer container,
                                  NativeWebRequest request,
                                  WebDataBinderFactory factory) {
        VerifiedUser verifiedUser = parameter.getParameterAnnotation(VerifiedUser.class);
        HttpServletRequest servletRequest = request.getNativeRequest(HttpServletRequest.class);

        if (!isCheckAuthority) {
            return baseUserService.getById(1L);
        }

        if (verifiedUser.value() == AuthType.APP) {
            return resolveAppUser(servletRequest);
        }

        if (verifiedUser.value() == AuthType.CONSOLE) {
            return resolveConsoleUser(servletRequest);
        }

        return null;
    }

    private User resolveAppUser(HttpServletRequest request) {
        String signKey = SpringUtil.getProperty("application.sign.key");
        String sign = request.getParameter(signKey);
        if (BaseUtil.isEmpty(sign)) {
            return null;
        }
        Long userId = SignUtil.parseSign(sign);
        return BaseUtil.isEmpty(userId) ? null : baseUserService.getById(userId);
    }

    private User resolveConsoleUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        String sessionKey = SpringUtil.getProperty("application.session.key");
        Object value = session.getAttribute(sessionKey);
        if (value == null) {
            return null;
        }

        String sValue = (String) value;
        return JSON.parseObject(sValue, User.class);
    }
}