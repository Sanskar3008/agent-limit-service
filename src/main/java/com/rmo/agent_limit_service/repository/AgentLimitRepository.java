package com.rmo.agent_limit_service.repository;

import com.rmo.agent_limit_service.entity.AgentLimit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AgentLimitRepository extends JpaRepository<AgentLimit, UUID> {
    Optional<AgentLimit> findByAgentIdAndIsActiveTrue(UUID agentId);
}
