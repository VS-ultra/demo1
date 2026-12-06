package com.example.requestid;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class RequestIdAutoConfiguration {

    @Bean
    @ConditionalOnProperty(
            prefix = "request-id",
            name = "enabled",
            havingValue = "true",
            matchIfMissing = true
    )
    RequestIdFilter requestIdFilter() {
        return new RequestIdFilter();
    }
}
