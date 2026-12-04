package com.beat.mall.user.center;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class CorsConfig {

    private CorsConfiguration buildConfig() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.setAllowCredentials(true);

        List<String> allowedOriginPatterns = new ArrayList<>();

        // ========== app 端（H5、小程序）==========
        allowedOriginPatterns.add("http://web.console.vvlife.com:8181");
        allowedOriginPatterns.add("https://xcx.vvlife.vip");
        allowedOriginPatterns.add("https://h5.vvlife.vip");
        allowedOriginPatterns.add("https://h5.server.vvlife.vip");

        // ========== console 后台管理端 ==========
        allowedOriginPatterns.add("http://web.console.mlz.red:8181");
        allowedOriginPatterns.add("https://web.console.mlz.red:8181");
        allowedOriginPatterns.add("https://console.mlz.red");
        allowedOriginPatterns.add("https://console.server.mlz.red");

        corsConfiguration.setAllowedOriginPatterns(allowedOriginPatterns);
        corsConfiguration.addAllowedHeader("*");
        corsConfiguration.addAllowedMethod("*");

        return corsConfiguration;
    }

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", buildConfig());
        return new CorsFilter(source);
    }
}
