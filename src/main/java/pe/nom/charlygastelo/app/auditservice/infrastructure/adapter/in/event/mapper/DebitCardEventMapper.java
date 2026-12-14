package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.shared.avro.*;

@Component
public class DebitCardEventMapper {
    public AuditCreateCommand toCommand(DebitCardCreatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getDebitCardId().toString()
        );
    }

    public AuditCreateCommand toCommand(DebitCardUpdatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getDebitCardId().toString()
        );
    }

    public AuditCreateCommand toCommand(DebitCardDeletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getDebitCardId().toString()
        );
    }
}
