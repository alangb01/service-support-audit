package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;
//
//import org.apache.avro.Schema;
//import org.apache.avro.specific.SpecificRecordBase;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
//import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
//import pe.nom.charlygastelo.app.shared.avro.dto.AccountClosedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.AccountCreatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.AccountDeletedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.AccountUpdatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CardBlockedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CardCreatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CardDeletedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CardUpdatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CreditChargedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CreditCreatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CreditDeletedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CreditOverdueEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CreditPaidEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CreditUpdatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CustomerCreatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.CustomerUpdatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.MovementCreatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.MovementDeletedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.NotificationFailedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.NotificationSentEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCompletedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.TransactionCreatedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.TransactionDeletedEvent;
//import pe.nom.charlygastelo.app.shared.avro.dto.TransactionFailedEvent;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class AuditEventConsumer {
//
//    private final AvroJsonDeserializer deserializer;
//    private final AuditEventMapper mapper;
//    private final CreateAuditUseCase createAuditUseCase;
//
//    @KafkaListener(topics = "${topic.customer-created}", groupId = "audit-service")
//    public void consumeCustomerCreated(String message) {
//        consume(message, CustomerCreatedEvent.class, CustomerCreatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.customer-updated}", groupId = "audit-service")
//    public void consumeCustomerUpdated(String message) {
//        consume(message, CustomerUpdatedEvent.class, CustomerUpdatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.account-created}", groupId = "audit-service")
//    public void consumeAccountCreated(String message) {
//        consume(message, AccountCreatedEvent.class, AccountCreatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.account-updated}", groupId = "audit-service")
//    public void consumeAccountUpdated(String message) {
//        consume(message, AccountUpdatedEvent.class, AccountUpdatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.account-closed}", groupId = "audit-service")
//    public void consumeAccountClosed(String message) {
//        consume(message, AccountClosedEvent.class, AccountClosedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.account-deleted}", groupId = "audit-service")
//    public void consumeAccountDeleted(String message) {
//        consume(message, AccountDeletedEvent.class, AccountDeletedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.card-created}", groupId = "audit-service")
//    public void consumeCardCreated(String message) {
//        consume(message, CardCreatedEvent.class, CardCreatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.card-updated}", groupId = "audit-service")
//    public void consumeCardUpdated(String message) {
//        consume(message, CardUpdatedEvent.class, CardUpdatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.card-blocked}", groupId = "audit-service")
//    public void consumeCardBlocked(String message) {
//        consume(message, CardBlockedEvent.class, CardBlockedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.card-deleted}", groupId = "audit-service")
//    public void consumeCardDeleted(String message) {
//        consume(message, CardDeletedEvent.class, CardDeletedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.credit-created}", groupId = "audit-service")
//    public void consumeCreditCreated(String message) {
//        consume(message, CreditCreatedEvent.class, CreditCreatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.credit-updated}", groupId = "audit-service")
//    public void consumeCreditUpdated(String message) {
//        consume(message, CreditUpdatedEvent.class, CreditUpdatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.credit-paid}", groupId = "audit-service")
//    public void consumeCreditPaid(String message) {
//        consume(message, CreditPaidEvent.class, CreditPaidEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.credit-charged}", groupId = "audit-service")
//    public void consumeCreditCharged(String message) {
//        consume(message, CreditChargedEvent.class, CreditChargedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.credit-overdue}", groupId = "audit-service")
//    public void consumeCreditOverdue(String message) {
//        consume(message, CreditOverdueEvent.class, CreditOverdueEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.credit-deleted}", groupId = "audit-service")
//    public void consumeCreditDeleted(String message) {
//        consume(message, CreditDeletedEvent.class, CreditDeletedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.transaction-created}", groupId = "audit-service")
//    public void consumeTransactionCreated(String message) {
//        consume(message, TransactionCreatedEvent.class, TransactionCreatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.transaction-completed}", groupId = "audit-service")
//    public void consumeTransactionCompleted(String message) {
//        consume(message, TransactionCompletedEvent.class, TransactionCompletedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.transaction-failed}", groupId = "audit-service")
//    public void consumeTransactionFailed(String message) {
//        consume(message, TransactionFailedEvent.class, TransactionFailedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.transaction-deleted}", groupId = "audit-service")
//    public void consumeTransactionDeleted(String message) {
//        consume(message, TransactionDeletedEvent.class, TransactionDeletedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.movement-created}", groupId = "audit-service")
//    public void consumeMovementCreated(String message) {
//        consume(message, MovementCreatedEvent.class, MovementCreatedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.movement-deleted}", groupId = "audit-service")
//    public void consumeMovementDeleted(String message) {
//        consume(message, MovementDeletedEvent.class, MovementDeletedEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.notification-sent}", groupId = "audit-service")
//    public void consumeNotificationSent(String message) {
//        consume(message, NotificationSentEvent.class, NotificationSentEvent.getClassSchema());
//    }
//
//    @KafkaListener(topics = "${topic.notification-failed}", groupId = "audit-service")
//    public void consumeNotificationFailed(String message) {
//        consume(message, NotificationFailedEvent.class, NotificationFailedEvent.getClassSchema());
//    }
//
//    private <T extends SpecificRecordBase> void consume(
//            String message,
//            Class<T> eventClass,
//            Schema schema) {
//
//        String eventName = eventClass.getSimpleName();
//
//        log.info("Audit event received. eventClass={}", eventName);
//
//        try {
//            T event = deserializer.deserialize(message, eventClass, schema);
//
//            Audit audit = mapper.toAudit(event);
//
//            createAuditUseCase.execute(audit)
//                    .subscribe(
//                            saved -> log.info(
//                                    "Audit saved successfully. auditId={}, eventType={}, source={}",
//                                    saved.id(),
//                                    saved.eventType(),
//                                    saved.source()
//                            ),
//                            error -> log.error(
//                                    "Error saving audit. eventClass={}, reason={}",
//                                    eventName,
//                                    error.getMessage(),
//                                    error
//                            )
//                    );
//
//        }
//        catch (Exception e) {
//            log.error(
//                    "Error consuming audit event. eventClass={}, reason={}",
//                    eventName,
//                    e.getMessage(),
//                    e
//            );
//        }
//    }
//}