package com.rmo.agent_limit_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "agent_limit")
@Getter
@Setter
public class AgentLimit {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID agentId;

    @Column(nullable = false)
    private BigDecimal dailyLimitAmount;

    @Column(nullable = false)
    private BigDecimal consumedAmount;

    private boolean isActive;
}
