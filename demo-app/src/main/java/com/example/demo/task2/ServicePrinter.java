package com.example.demo.task2;

import java.util.Arrays;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@RequiredArgsConstructor
public class ServicePrinter implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(ServicePrinter.class);

    private final ApplicationContext applicationContext;

    @Override
    public void run(@NonNull ApplicationArguments args) {
        String[] names = applicationContext.getBeanNamesForAnnotation(Service.class);
        Arrays.sort(names);
        logger.info("Service beans: {}", String.join(", ", names));
    }
}
