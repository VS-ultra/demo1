package com.example.demo.task1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RequestLogService {

    private static final Logger logger = LoggerFactory.getLogger(RequestLogService.class);

    public String logRequest(String requestId) {
        String effectiveRequestId = requestId == null ? "no-id" : requestId;
        logger.info("Request ID: {}", effectiveRequestId);
        return effectiveRequestId;
    }
}
