package com.s2i.comun.config.audit;

import lombok.RequiredArgsConstructor;
import org.hibernate.envers.RevisionListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditRevisionListener implements RevisionListener {

    private final AuthService authService;

    @Override
    public void newRevision(Object revisionEntity) {
        String currentUser = authService.getPrincipalSub();

        AuditRevisionEntity auditRevisionEntity = (AuditRevisionEntity) revisionEntity;
        auditRevisionEntity.setUserId(currentUser);
    }
}
