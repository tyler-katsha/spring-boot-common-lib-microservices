package com.tylers.common;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@AutoConfiguration
public class CommonAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public GlobalExceptionHandler exceptionHandler(){
        return new GlobalExceptionHandler();
    }

    @Bean
    public CorrelationIdInterceptor correlationIdInterceptor(){
        return new CorrelationIdInterceptor();
    }

    @Bean
    public WebMvcConfigurer correlationIdWebMvcConfigurer(CorrelationIdInterceptor correlationIdInterceptor) {
        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(@NonNull InterceptorRegistry registry) {
                registry.addInterceptor(correlationIdInterceptor);
            }
        };
    }

    @Bean
    @ConditionalOnMissingBean
    public RestClient restClient(){
        return RestClient.builder()
                .defaultHeader("X-Source-System","mini-ecommerce")
                .requestInterceptor(new CorrelationIdClientInterceptor())
                .build();
    }
}
