package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.shared.avro.dto.MovementCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.MovementDeletedEvent;

@Component
public class MovementEventMapper {
    public AuditCreateCommand toCommand(MovementCreatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getMovementId().toString()
        );
    }

    public AuditCreateCommand toCommand(MovementDeletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getMovementId().toString()
        );
    }
}
