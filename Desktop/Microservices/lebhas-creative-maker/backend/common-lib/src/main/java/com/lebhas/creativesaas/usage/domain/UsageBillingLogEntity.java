package com.lebhas.creativesaas.usage.domain;

import com.lebhas.creativesaas.common.audit.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Entity
@Table(name = "usage_billing_logs", schema = "platform")
public class UsageBillingLogEntity extends TenantAwareEntity {

    @Column(name = "generated_version_id", nullable = false, updatable = false)
    private UUID generatedVersionId;

    @Column(name = "usage_type", length = 80)
    private String usageType;

    @Column(name = "credit_transaction_id")
    private UUID creditTransactionId;

    @Column(name = "amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(name = "status", length = 20)
    private String status;

    protected UsageBillingLogEntity() {
    }

    public static UsageBillingLogEntity create(
            UUID workspaceId,
            UUID generatedVersionId,
            String usageType,
            UUID creditTransactionId,
            BigDecimal amount,
            String status
    ) {
        UsageBillingLogEntity entity = new UsageBillingLogEntity();
        entity.assignWorkspace(workspaceId);
        entity.generatedVersionId = generatedVersionId;
        entity.usageType = usageType;
        entity.creditTransactionId = creditTransactionId;
        entity.amount = amount.setScale(4, RoundingMode.HALF_UP);
        entity.status = status;
        return entity;
    }

    public UUID getGeneratedVersionId() {
        return generatedVersionId;
    }
}
