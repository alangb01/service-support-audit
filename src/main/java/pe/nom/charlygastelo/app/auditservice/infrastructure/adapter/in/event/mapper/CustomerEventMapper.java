package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.shared.avro.dto.CustomerCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CustomerDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CustomerUpdatedEvent;

import java.time.Instant;

@Component
public class CustomerEventMapper {
    public AuditCreateCommand toCommand(CustomerCreatedEvent event) {
        return new AuditCreateCommand(
            event.getEventId().toString(),
            event.getEventType().toString(),
            event.getSource().toString(),
            event.getOccurredAt().toString(),
            null,
            event.getCustomerId().toString()
        );
    }

    public AuditCreateCommand toCommand(CustomerUpdatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getCustomerId().toString()
        );
    }

    public AuditCreateCommand toCommand(CustomerDeletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getCustomerId().toString()
        );
    }
}
