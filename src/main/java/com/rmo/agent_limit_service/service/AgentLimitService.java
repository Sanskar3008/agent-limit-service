package com.rmo.agent_limit_service.service;

import com.rmo.agent_limit_service.dto.LimitResponseDto;
import com.rmo.agent_limit_service.dto.RemainingBalanceResponseDto;
import com.rmo.agent_limit_service.dto.ValidateResponseDto;
import com.rmo.agent_limit_service.entity.AgentDailyUsage;
import com.rmo.agent_limit_service.entity.AgentLimit;
import com.rmo.agent_limit_service.exception.BusinessException;
import com.rmo.agent_limit_service.repository.AgentDailyUsageRepository;
import com.rmo.agent_limit_service.repository.AgentLimitRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AgentLimitService {

    private final AgentLimitRepository limitRepo;
    private final AgentDailyUsageRepository usageRepo;

    public LimitResponseDto getLimit(UUID agentId) {
        AgentLimit limit = limitRepo.findByAgentIdAndIsActiveTrue(agentId)
                .orElseThrow(() -> new BusinessException("LIMIT_NOT_FOUND"));

        AgentDailyUsage usage = usageRepo
                .findByAgentIdAndUsageDate(agentId, LocalDate.now())
                .orElse(null);

        BigDecimal used = usage == null ? BigDecimal.ZERO : usage.getUsedAmount();
        BigDecimal remaining = limit.getDailyLimitAmount().subtract(used);

        return new LimitResponseDto(agentId,
                limit.getDailyLimitAmount(),
                used,
                remaining);
    }

    public ValidateResponseDto validate(UUID agentId, BigDecimal amount) {
        LimitResponseDto limit = getLimit(agentId);

        if (limit.getRemaining().compareTo(amount) < 0) {
            return ValidateResponseDto.notAllowed();
        }

        return ValidateResponseDto.allowed(
                limit.getRemaining().subtract(amount)
        );
    }

    public void consume(UUID agentId, BigDecimal amount) {
        AgentDailyUsage usage = usageRepo
                .findByAgentIdAndUsageDate(agentId, LocalDate.now())
                .orElseGet(() -> {
                    AgentDailyUsage u = new AgentDailyUsage();
                    u.setAgentId(agentId);
                    u.setUsageDate(LocalDate.now());
                    u.setUsedAmount(BigDecimal.ZERO);
                    return u;
                });

        usage.setUsedAmount(usage.getUsedAmount().add(amount));
        usageRepo.save(usage);
    }

    public RemainingBalanceResponseDto getRemainingBalance(UUID agentId) {

        AgentLimit limit = limitRepo.findByAgentIdAndIsActiveTrue(agentId)
                .orElseThrow(() -> new RuntimeException("AGENT_LIMIT_NOT_FOUND"));

        BigDecimal remaining = limit.getDailyLimitAmount()
                .subtract(limit.getConsumedAmount());

        return new RemainingBalanceResponseDto(
                agentId,
                limit.getDailyLimitAmount(),
                limit.getConsumedAmount(),
                remaining
        );
    }

}
