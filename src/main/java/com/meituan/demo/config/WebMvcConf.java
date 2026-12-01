package com.meituan.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConf implements WebMvcConfigurer {

    /**
     * 解决 Swagger2 静态资源无法访问的问题
     * 不需要拦截 /**，放行特定的 Swagger 路径即可
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("swagger-ui.html")
                .addResourceLocations("classpath:/META-INF/resources/");

        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/");

        // 如果你确实有自己自定义的静态图片/文件放在 static 下，保留下面这行
        // registry.addResourceHandler("/static/**").addResourceLocations("classpath:/static/");
    }

    /**
     * 关键改动 2：配置全局跨域，允许 Vue 前端请求后端接口
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 所有的当前站点的请求路径
                .allowedOriginPatterns("*") // 所有的外部域都可跨域访问 (Spring Boot 2.4+ 推荐写法)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的请求方式
                .allowedHeaders("*") // 允许所有的请求头
                .allowCredentials(true) // 是否允许跨域携带 Cookie/Token
                .maxAge(3600); // 预检请求（OPTIONS）的缓存时间，减少请求次数
    }
}

/***
 *
 * 建议你把当前的文件内容替换为以下代码。这既解决了 Swagger 访问问题，又解决了跨域问题，且不会破坏 Spring Boot 默认配置：
 */
