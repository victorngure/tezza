package com.mwananchigo.communicationservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;

@Configuration
public class AuditConfig {
    private final AuditUsernameResolver auditUsernameResolver;

    public AuditConfig(AuditUsernameResolver auditUsernameResolver) {
        this.auditUsernameResolver = auditUsernameResolver;
    }

    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> java.util.Optional.of(auditUsernameResolver.resolve());
    }
}
