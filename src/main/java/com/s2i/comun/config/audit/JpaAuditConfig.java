package com.s2i.comun.config.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "customAuditProvider")
@RequiredArgsConstructor
public class JpaAuditConfig {

    private final AuthService authService;

    @Bean
    public AuditorAware<String> customAuditProvider() {
        return new AuditAwareImpl(authService);
    }
}
