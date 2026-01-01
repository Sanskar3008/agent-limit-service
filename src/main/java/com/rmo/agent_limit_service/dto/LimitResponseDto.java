package com.rmo.agent_limit_service.dto;



import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LimitResponseDto {

    private UUID agentId;
    private BigDecimal dailyLimit;
    private BigDecimal usedToday;
    private BigDecimal remaining;
}
