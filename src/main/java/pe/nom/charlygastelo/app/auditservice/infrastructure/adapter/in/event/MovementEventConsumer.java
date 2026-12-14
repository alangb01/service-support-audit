package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.MovementEventMapper;
import pe.nom.charlygastelo.app.shared.avro.dto.MovementCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.MovementDeletedEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class MovementEventConsumer {
    private final MovementEventMapper movementAuditMapper;
    private final CreateAuditUseCase createAuditUseCase;

    @KafkaListener(topics = "${topic.movement-created}", groupId = "audit-service")
    public void consumeMovementRequest(MovementCreatedEvent event) {
        try {
            log.debug("Deserializing MovementRequestEvent. rawMessage={}", event.toString());

            AuditCreateCommand cmd = movementAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

//    @KafkaListener(topics = "${topic.movement-updated}", groupId = "audit-service")
//    public void consumeMovementRequest(MovementUpdatedEvent event) {
//
//        try {
//            log.debug("Deserializing . rawMessage={}", event.toString());
//
//            AuditCreateCommand cmd = movementAuditMapper.toCommand(event);
//            createAuditUseCase.execute(cmd).subscribe();
//        } catch (Exception e) {
//            log.error("Fatal error processing reason={}", e.getMessage(), e);
//        }
//    }

    @KafkaListener(topics = "${topic.movement-deleted}", groupId = "audit-service")
    public void consumeMovementDeletedEvent(MovementDeletedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd =movementAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }
}
