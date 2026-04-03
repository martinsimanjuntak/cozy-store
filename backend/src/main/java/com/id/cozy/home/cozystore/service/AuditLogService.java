package com.id.cozy.home.cozystore.service;

import com.id.cozy.home.cozystore.dto.AuditLogResponse;
import com.id.cozy.home.cozystore.entity.AuditLogEntity;
import com.id.cozy.home.cozystore.repository.AuditLogRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Transactional
    public void log(String actionType, String actor, String entityName, Long entityId, String details) {
        auditLogRepository.save(new AuditLogEntity(actionType, actor, entityName, entityId, details));
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAuditLogs() {
        return auditLogRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private AuditLogResponse toResponse(AuditLogEntity auditLog) {
        return new AuditLogResponse(
                auditLog.getId(),
                auditLog.getActionType(),
                auditLog.getActor(),
                auditLog.getEntityName(),
                auditLog.getEntityId(),
                auditLog.getDetails(),
                auditLog.getCreatedAt()
        );
    }
}
