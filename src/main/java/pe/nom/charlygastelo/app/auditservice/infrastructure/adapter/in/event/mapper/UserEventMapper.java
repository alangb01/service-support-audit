package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.shared.avro.dto.UserCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.UserDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.UserUpdatedEvent;

@Component
public class UserEventMapper {
    public AuditCreateCommand toCommand(UserCreatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getUserId().toString()
        );
    }

    public AuditCreateCommand toCommand(UserUpdatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getUserId().toString()
        );
    }

    public AuditCreateCommand toCommand(UserDeletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getUserId().toString()
        );
    }
}
