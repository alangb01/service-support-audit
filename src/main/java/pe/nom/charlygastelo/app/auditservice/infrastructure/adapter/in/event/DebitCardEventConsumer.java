package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.DebitCardEventMapper;
import pe.nom.charlygastelo.app.shared.avro.DebitCardCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.DebitCardDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.DebitCardUpdatedEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class DebitCardEventConsumer {
    private final DebitCardEventMapper debitCardAuditMapper;
    private final CreateAuditUseCase createAuditUseCase;

    @KafkaListener(topics = "${topic.debit-card-created}", groupId = "audit-service")
    public void consumeDebitCardRequest(DebitCardCreatedEvent event) {
        try {
            log.debug("Deserializing DebitCardRequestEvent. rawMessage={}", event.toString());

            AuditCreateCommand cmd = debitCardAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.debit-card-updated}", groupId = "audit-service")
    public void consumeDebitCardRequest(DebitCardUpdatedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd = debitCardAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.debit-card-deleted}", groupId = "audit-service")
    public void consumeDebitCardDeletedEvent(DebitCardDeletedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd =debitCardAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }
}
