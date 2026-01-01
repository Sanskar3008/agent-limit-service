package com.rmo.agent_limit_service.dto;



import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidateRequestDto {

    private BigDecimal transactionAmount;
}
