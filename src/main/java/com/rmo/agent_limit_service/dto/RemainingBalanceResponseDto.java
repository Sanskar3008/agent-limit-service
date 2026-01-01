package com.rmo.agent_limit_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class RemainingBalanceResponseDto {

    private UUID agentId;

    private BigDecimal dailyLimitAmount;

    private BigDecimal consumedAmount;

    private BigDecimal remainingBalance;
}
