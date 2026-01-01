package com.rmo.agent_limit_service.repository;

import com.rmo.agent_limit_service.entity.AgentDailyUsage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface AgentDailyUsageRepository
        extends JpaRepository<AgentDailyUsage, UUID> {

    Optional<AgentDailyUsage> findByAgentIdAndUsageDate(UUID agentId, LocalDate usageDate);
}
