package com.example.demo.task3;

import java.util.UUID;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

@Service
@Profile("tx-demo")
@RequiredArgsConstructor
public class TransactionService {

    private final PlatformTransactionManager transactionManager;
    private final JdbcTemplate jdbcTemplate;

    public void placeOrder(UUID orderId, boolean rollBackOrder) {
        TransactionTemplate orderTransaction = new TransactionTemplate(transactionManager);
        orderTransaction.executeWithoutResult(status -> {
            jdbcTemplate.update("INSERT INTO demo_orders (id) VALUES (?)", orderId);
            recordOrderAttempt(orderId);
            if (rollBackOrder) {
                status.setRollbackOnly();
            }
        });
    }

    private void recordOrderAttempt(UUID orderId) {
        TransactionTemplate auditTransaction = new TransactionTemplate(transactionManager);
        auditTransaction.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
        auditTransaction.executeWithoutResult(status ->
                jdbcTemplate.update("INSERT INTO demo_order_audit (order_id) VALUES (?)", orderId));
    }
}
