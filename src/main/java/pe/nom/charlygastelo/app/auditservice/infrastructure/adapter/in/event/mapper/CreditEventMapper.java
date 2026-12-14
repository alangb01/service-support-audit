package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.shared.avro.dto.*;

@Component
public class CreditEventMapper {
    public AuditCreateCommand toCommand(CreditCreatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getCreditId().toString()
        );
    }

    public AuditCreateCommand toCommand(CreditUpdatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getCreditId().toString()
        );
    }

    public AuditCreateCommand toCommand(CreditDeletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getCreditId().toString()
        );
    }
}
