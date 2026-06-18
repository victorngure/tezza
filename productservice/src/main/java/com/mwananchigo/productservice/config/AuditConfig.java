package com.mwananchigo.productservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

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
