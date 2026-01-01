package com.rmo.agent_limit_service.controller;

import com.rmo.agent_limit_service.dto.ConsumeRequestDto;
import com.rmo.agent_limit_service.dto.LimitResponseDto;
import com.rmo.agent_limit_service.dto.ValidateRequestDto;
import com.rmo.agent_limit_service.dto.ValidateResponseDto;
import com.rmo.agent_limit_service.service.AgentLimitService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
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
            @RequestAttribute("jwtAgentId") UUID jwtAgentId) {

        System.out.println("Path agentId: " + agentId);
        System.out.println("JWT agentId: " + jwtAgentId);

        validateAgent(agentId, jwtAgentId);
        return service.getLimit(agentId);
    }

    @PostMapping("/validate")
    public ValidateResponseDto validate(
            @PathVariable UUID agentId,
            @RequestBody ValidateRequestDto dto,
            @RequestAttribute("jwtAgentId") UUID jwtAgentId) {

        validateAgent(agentId, jwtAgentId);
        return service.validate(agentId, dto.getTransactionAmount());
    }

    @PostMapping("/consume")
    public void consume(
            @PathVariable UUID agentId,
            @RequestBody ConsumeRequestDto dto,
            @RequestAttribute("jwtAgentId") UUID jwtAgentId) {

        validateAgent(agentId, jwtAgentId);
        service.consume(agentId, dto.getAmount());
    }

    private void validateAgent(UUID pathId, UUID jwtId) {
        if (!pathId.equals(jwtId)) {
            throw new AccessDeniedException("AGENT_MISMATCH");
        }
    }
}
