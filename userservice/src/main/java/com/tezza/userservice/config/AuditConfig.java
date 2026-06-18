package com.tezza.userservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditConfig {
    private final AuditUsernameResolver auditUsernameResolver;

    public AuditConfig(AuditUsernameResolver auditUsernameResolver) {
        this.auditUsernameResolver = auditUsernameResolver;
    }

    @Bean(name = "auditorProvider")
    public AuditorAware<String> auditorProvider() {
        return () -> java.util.Optional.of(auditUsernameResolver.resolve());
    }
}
