package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest.mapper;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest.response.AuditResponse;

@Component
public class AuditRestMapper {

    public AuditResponse toResponse(Audit audit) {
        return new AuditResponse(
                audit.id(),
                audit.eventId(),
                audit.eventType(),
                audit.source(),
                audit.correlationId(),
                audit.data(),
                toLocalDateTime(audit.occurredAt()),
                toLocalDateTime(audit.createdAt())
        );
    }

    private LocalDateTime toLocalDateTime(Instant value) {
        return value == null
                ? null
                : value.atZone(ZoneId.systemDefault()).toLocalDateTime();
    }
}
