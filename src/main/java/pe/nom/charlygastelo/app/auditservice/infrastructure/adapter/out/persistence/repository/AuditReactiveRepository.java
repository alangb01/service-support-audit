package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.document.AuditDocument;
import reactor.core.publisher.Flux;

public interface AuditReactiveRepository
        extends ReactiveMongoRepository<AuditDocument, String> {

    Flux<AuditDocument> findByEventType(String eventType);

    Flux<AuditDocument> findByAggregateId(String aggregateId);
}