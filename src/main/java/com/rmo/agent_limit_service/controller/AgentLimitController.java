package com.rmo.agent_limit_service.controller;

import com.rmo.agent_limit_service.dto.*;
import com.rmo.agent_limit_service.service.AgentLimitService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/agents/{agentId}")
@RequiredArgsConstructor
public class AgentLimitController {

    private final AgentLimitService service;

    @GetMapping("/limit")
    public LimitResponseDto getLimit(
            @PathVariable UUID agentId,
            Authentication authentication) {

        UUID jwtAgentId = (UUID) authentication.getPrincipal();

        validateAgent(agentId, jwtAgentId);
        return service.getLimit(agentId);
    }

    @PostMapping("/validate")
    public ValidateResponseDto validate(
            @PathVariable UUID agentId,
            @RequestBody ValidateRequestDto dto,
            Authentication authentication) {

        UUID jwtAgentId = (UUID) authentication.getPrincipal();

        validateAgent(agentId, jwtAgentId);
        return service.validate(agentId, dto.getTransactionAmount());
    }

    @PostMapping("/consume")
    public void consume(
            @PathVariable UUID agentId,
            @RequestBody ConsumeRequestDto dto,
            Authentication authentication) {

        UUID jwtAgentId = (UUID) authentication.getPrincipal();

        validateAgent(agentId, jwtAgentId);
        service.consume(agentId, dto.getAmount());
    }
    @GetMapping("/remaining-balance")
    public RemainingBalanceResponseDto getRemainingBalance(
            @PathVariable UUID agentId,
            Authentication authentication){

        UUID jwtAgentId = (UUID) authentication.getPrincipal();

        validateAgent(agentId, jwtAgentId);
        validateAgent(agentId, jwtAgentId);
        return service.getRemainingBalance(agentId);
    }


    private void validateAgent(UUID pathId, UUID jwtId) {
        if (!pathId.equals(jwtId)) {
            throw new AccessDeniedException("AGENT_MISMATCH");
        }
    }
}
