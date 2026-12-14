package pe.nom.charlygastelo.app.auditservice.domain.model;

import java.time.Instant;
import java.time.LocalDateTime;

public record Audit(
        String id,
        String eventId,
        String eventType,
        String source,
        String correlationId,
        String data,
        Instant occurredAt,
        Instant createdAt
) {
}