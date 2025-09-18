package com.s2i.comun.config.audit;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AuditAwareImpl implements AuditorAware<String> {

    private final AuthService authService;

    @Override
    @NonNull
    public Optional<String> getCurrentAuditor() {
        String principalSub = authService.getPrincipalSub();
        return Optional
                .of(principalSub);
    }
}
