package pe.nom.charlygastelo.app.auditservice.domain.model;

import java.time.LocalDateTime;

public record Audit(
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