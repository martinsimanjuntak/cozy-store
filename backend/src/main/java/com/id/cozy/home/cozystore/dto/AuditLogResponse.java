package com.id.cozy.home.cozystore.dto;

import java.time.LocalDateTime;

public record AuditLogResponse(
        Long id,
        String actionType,
        String actor,
        String entityName,
        Long entityId,
        String details,
        LocalDateTime createdAt
) {
}
