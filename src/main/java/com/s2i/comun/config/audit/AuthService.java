package com.s2i.comun.config.audit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    @Value("${security.recover.userid.token:true}")
    private boolean recoverUserIdFromToken;
    @Value("${security.audit.userid:testing_user}")
    private String auditUserId;

    public String getPrincipalSub() {
        try {
            if (!recoverUserIdFromToken) return auditUserId;
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            return (String) ((JwtAuthenticationToken) authentication).getTokenAttributes().get("sub");
        } catch (Exception e) {
            log.error("Error recuperando el usuario del token: {}", e.getMessage());
            throw e;
        }
    }

}
