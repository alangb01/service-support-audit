package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event.mapper.TransactionEventMapper;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCompletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCreatedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionDeletedEvent;
import pe.nom.charlygastelo.app.shared.avro.dto.TransactionFailedEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransactionEventConsumer {
    private final TransactionEventMapper transactionAuditMapper;
    private final CreateAuditUseCase createAuditUseCase;

    @KafkaListener(topics = "${topic.transaction-created}", groupId = "audit-service")
    public void consumeTransactionRequest(TransactionCreatedEvent event) {
        try {
            log.debug("Deserializing TransactionRequestEvent. rawMessage={}", event.toString());

            AuditCreateCommand cmd = transactionAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

//    @KafkaListener(topics = "${topic.transaction-updated}", groupId = "audit-service")
//    public void consumeTransactionRequest(TransactionUpdatedEvent event) {
//
//        try {
//            log.debug("Deserializing . rawMessage={}", event.toString());
//
//            AuditCreateCommand cmd = transactionAuditMapper.toCommand(event);
//            createAuditUseCase.execute(cmd).subscribe();
//        } catch (Exception e) {
//            log.error("Fatal error processing reason={}", e.getMessage(), e);
//        }
//    }

    @KafkaListener(topics = "${topic.transaction-deleted}", groupId = "audit-service")
    public void consumeTransactionDeletedEvent(TransactionDeletedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd =transactionAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.transaction-completed}", groupId = "audit-service")
    public void consumeTransactionRequest(TransactionCompletedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd = transactionAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }

    @KafkaListener(topics = "${topic.transaction-failed}", groupId = "audit-service")
    public void consumeTransactionRequest(TransactionFailedEvent event) {

        try {
            log.debug("Deserializing . rawMessage={}", event.toString());

            AuditCreateCommand cmd = transactionAuditMapper.toCommand(event);
            createAuditUseCase.execute(cmd).subscribe();
        } catch (Exception e) {
            log.error("Fatal error processing reason={}", e.getMessage(), e);
        }
    }
}
