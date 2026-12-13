package com.acme.system.web;

import java.time.OffsetDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 系统级探活接口，供前端联调、部署后冒烟验证使用。
 */
@RestController
@RequestMapping("/api/v1/system")
public class SystemController {

    private final String applicationName;
    private final String applicationVersion;

    public SystemController(@Value("${spring.application.name:acme-backend}") String applicationName,
                            @Value("${info.app.version:dev}") String applicationVersion) {
        this.applicationName = applicationName;
        this.applicationVersion = applicationVersion;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse(
                "UP",
                applicationName,
                applicationVersion,
                OffsetDateTime.now()
        );
    }

    public record HealthResponse(String status,
                                 String application,
                                 String version,
                                 OffsetDateTime timestamp) {
    }
}
