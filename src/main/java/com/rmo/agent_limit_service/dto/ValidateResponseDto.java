package com.rmo.agent_limit_service.dto;



import java.math.BigDecimal;

import lombok.Getter;

@Getter
public class ValidateResponseDto {

    private boolean allowed;
    private BigDecimal remainingAfter;
    private String reason;

    private ValidateResponseDto(boolean allowed, BigDecimal remainingAfter, String reason) {
        this.allowed = allowed;
        this.remainingAfter = remainingAfter;
        this.reason = reason;
    }

    public static ValidateResponseDto allowed(BigDecimal remainingAfter) {
        return new ValidateResponseDto(true, remainingAfter, null);
    }

    public static ValidateResponseDto notAllowed() {
        return new ValidateResponseDto(false, null, "DAILY_LIMIT_EXCEEDED");
    }
}

