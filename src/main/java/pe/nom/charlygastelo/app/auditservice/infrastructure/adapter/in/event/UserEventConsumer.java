package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.AccountEventMapper;
import pe.nom.charlygastelo.app.shared.avro.dto.AccountCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.AccountDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.AccountUpdatedEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserEventConsumer {
    private final AccountEventMapper userAuditMapper;
    private final CreateAuditUseCase createAuditUseCase;

    @KafkaListener(topics = "${topic.user-created}", groupId = "audit-service")
    public void consumeAccountRequest(AccountCreatedEvent event) {
        try {
            log.debug("Deserializing. rawMessage={}", event.toString());

            AuditCreateCommand cmd = userAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.user-updated}", groupId = "audit-service")
    public void consumeAccountRequest(AccountUpdatedEvent event) {

        try {
            log.debug("Deserializing. rawMessage={}", event.toString());

            AuditCreateCommand cmd = userAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.user-deleted}", groupId = "audit-service")
    public void consumeAccountDeletedEvent(AccountDeletedEvent event) {

        try {
            log.debug("Deserializing. rawMessage={}", event.toString());

            AuditCreateCommand cmd =userAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }
}
