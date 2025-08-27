//package com.mogi.chat.settings.cors;
//
//import org.apache.catalina.filters.CorsFilter;
//import org.springframework.boot.web.servlet.FilterRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class CORSConfig {
//
//    @Bean
//    public FilterRegistrationBean corsFilterRegistration() {
//        FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean();
//
//        filterRegistrationBean.setFilter(new CorsFilter());
//        filterRegistrationBean.addUrlPatterns(new String[]{"/*"});
//        filterRegistrationBean.setName("coreFilter");
//        filterRegistrationBean.setOrder(1);
//        filterRegistrationBean.setEnabled(true);
//
//        return filterRegistrationBean;
//    }
//}
