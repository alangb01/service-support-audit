package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.CustomerEventMapper;
import pe.nom.charlygastelo.app.shared.avro.dto.CustomerCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CustomerDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.CustomerUpdatedEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerEventConsumer {
    private final CustomerEventMapper customerAuditMapper;
    private final CreateAuditUseCase createAuditUseCase;

    @KafkaListener(topics = "${topic.customer-created}", groupId = "audit-service")
    public void consumeCustomerRequest(CustomerCreatedEvent event) {
        try {
            log.debug("Deserializing CustomerRequestEvent. rawMessage={}", event.toString());

            AuditCreateCommand cmd = customerAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.customer-updated}", groupId = "audit-service")
    public void consumeCustomerRequest(CustomerUpdatedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd = customerAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.customer-deleted}", groupId = "audit-service")
    public void consumeCustomerDeletedEvent(CustomerDeletedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd =customerAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }
}
