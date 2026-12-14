package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.CreditEventMapper;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.CustomerEventMapper;
import pe.nom.charlygastelo.app.shared.avro.dto.*;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreditEventConsumer {
    private final CreditEventMapper creditAuditMapper;
    private final CreateAuditUseCase createAuditUseCase;

    @KafkaListener(topics = "${topic.credit-created}", groupId = "audit-service")
    public void consumeCreditCreatedEvent(CreditCreatedEvent event) {
        try {
            log.debug("Deserializing CustomerRequestEvent. rawMessage={}", event.toString());

            AuditCreateCommand cmd = creditAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.credit-updated}", groupId = "audit-service")
    public void consumeCreditUpdatedEvent(CreditUpdatedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd = creditAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.credit-deleted}", groupId = "audit-service")
    public void consumeCustomerDeletedEvent(CreditDeletedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd =creditAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }
}
