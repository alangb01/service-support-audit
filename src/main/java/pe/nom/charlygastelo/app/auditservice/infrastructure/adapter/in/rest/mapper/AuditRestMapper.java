package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest.mapper;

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
                audit.aggregateId(),
                audit.payload(),
                audit.occurredAt(),
                audit.createdAt()
        );
    }
}