package com.lebhas.creativesaas.usage.infrastructure.persistence;

import com.lebhas.creativesaas.common.jpa.TenantAwareRepository;
import com.lebhas.creativesaas.usage.domain.UsageBillingLogEntity;

import java.util.List;
import java.util.UUID;

public interface UsageBillingLogRepository extends TenantAwareRepository<UsageBillingLogEntity> {

    List<UsageBillingLogEntity> findAllByGeneratedVersionIdAndDeletedFalse(UUID generatedVersionId);
}
