package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;

import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.document.AuditDocument;

@Component
public class AuditPersistenceMapper {

    public AuditDocument toDocument(Audit audit) {
        return AuditDocument.builder()
                .id(audit.id())
                .eventId(audit.eventId())
                .eventType(audit.eventType())
                .source(audit.source())
                .aggregateId(audit.aggregateId())
                .payload(audit.payload())
                .occurredAt(audit.occurredAt())
                .createdAt(audit.createdAt())
                .build();
    }

    public Audit toDomain(AuditDocument document) {
        return new Audit(
                document.getId(),
                document.getEventId(),
                document.getEventType(),
                document.getSource(),
                document.getAggregateId(),
                document.getPayload(),
                document.getOccurredAt(),
                document.getCreatedAt()
        );
    }
}