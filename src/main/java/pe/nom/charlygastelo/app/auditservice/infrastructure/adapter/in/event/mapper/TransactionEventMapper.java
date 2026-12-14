package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper;

import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.shared.avro.dto.*;

@Component
public class TransactionEventMapper {
    public AuditCreateCommand toCommand(TransactionCreatedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getTransactionId().toString()
        );
    }


    public AuditCreateCommand toCommand(TransactionDeletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getTransactionId().toString()
        );
    }


    public AuditCreateCommand toCommand(TransactionFailedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getTransactionId().toString()
        );
    }

    public AuditCreateCommand toCommand(TransactionCompletedEvent event) {
        return new AuditCreateCommand(
                event.getEventId().toString(),
                event.getEventType().toString(),
                event.getSource().toString(),
                event.getOccurredAt().toString(),
                null,
                event.getTransactionId().toString()
        );
    }
}
