package com.example.demo.task3;

import java.util.Objects;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@Profile("tx-demo")
@RequiredArgsConstructor
class TransactionDemoRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(TransactionDemoRunner.class);

    private final TransactionService transactionService;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(@NonNull ApplicationArguments args) {
        verifyOrder(false);
        verifyOrder(true);
    }

    private void verifyOrder(boolean rollBackOrder) {
        UUID orderId = UUID.randomUUID();
        transactionService.placeOrder(orderId, rollBackOrder);

        long orders = Objects.requireNonNull(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM demo_orders WHERE id = ?", Long.class, orderId),
                "Missing order count");
        long auditEntries = Objects.requireNonNull(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM demo_order_audit WHERE order_id = ?", Long.class, orderId),
                "Missing audit entry count");

        int expectedOrders = rollBackOrder ? 0 : 1;
        if (orders != expectedOrders || auditEntries != 1) {
            throw new IllegalStateException(
                    "Unexpected transaction result: orders=" + orders + ", audit entries=" + auditEntries);
        }

        logger.info("Transaction demo (rollback={}): orders={}, audit entries={}", rollBackOrder, orders, auditEntries);
    }
}
