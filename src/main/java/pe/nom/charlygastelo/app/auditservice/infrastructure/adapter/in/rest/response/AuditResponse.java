package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest.response;

import java.time.LocalDateTime;

public record AuditResponse(
        String id,
        String eventId,
        String eventType,
        String source,
        String aggregateId,
        String payload,
        LocalDateTime occurredAt,
        LocalDateTime createdAt
) {
}