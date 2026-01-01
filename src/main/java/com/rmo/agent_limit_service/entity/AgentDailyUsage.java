package com.rmo.agent_limit_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "agent_daily_usage",
        uniqueConstraints = @UniqueConstraint(columnNames = {"agentId", "usageDate"}))
@Getter
@Setter
public class AgentDailyUsage {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID agentId;

    private LocalDate usageDate;

    private BigDecimal usedAmount;
}
