package com.enterprise.erp.backend.system;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.health.HealthEndpoint;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/system")
public class SystemHealthController {
    private final HealthEndpoint healthEndpoint;
    @Value("${spring.application.name:enterprise-erp-backend}")
    private String applicationName;

    public SystemHealthController(HealthEndpoint healthEndpoint) {
        this.healthEndpoint = healthEndpoint;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("application", applicationName,
                "status", healthEndpoint.health().getStatus().getCode(),
                "timestamp", Instant.now().toString(),
                "version", "0.1.0-SNAPSHOT");
    }
}
