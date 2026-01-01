package com.rmo.agent_limit_service.config;

import com.rmo.agent_limit_service.entity.AgentLimit;
import com.rmo.agent_limit_service.repository.AgentLimitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final AgentLimitRepository repo;

    @Override
    public void run(String... args) {
        AgentLimit limit = new AgentLimit();
        limit.setAgentId(UUID.fromString("11111111-1111-1111-1111-111111111111"));
        limit.setDailyLimitAmount(new BigDecimal("50000"));
        limit.setActive(true);
        limit.setConsumedAmount(BigDecimal.ZERO);
        repo.save(limit);
    }
}
