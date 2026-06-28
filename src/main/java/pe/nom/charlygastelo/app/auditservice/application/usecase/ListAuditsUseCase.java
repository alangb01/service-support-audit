package pe.nom.charlygastelo.app.auditservice.application.usecase;

import io.reactivex.rxjava3.core.Flowable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class ListAuditsUseCase {

    private final AuditRepositoryPort repository;

    public Flowable<Audit> all() {
        log.info("Listing all audit records");

        return repository.findAll()
                .doOnNext(audit ->
                        log.debug("Audit loaded. id={}, eventType={}",
                                audit.id(), audit.eventType()))
                .doOnComplete(() ->
                        log.info("Audit records listed successfully"))
                .doOnError(error ->
                        log.error("Error listing audit records: {}",
                                error.getMessage(), error));
    }

    public Flowable<Audit> byEventType(String eventType) {
        log.info("Listing audits by eventType={}", eventType);

        return repository.findByEventType(eventType);
    }

    public Flowable<Audit> byAggregateId(String aggregateId) {
        log.info("Listing audits by aggregateId={}", aggregateId);

        return repository.findByAggregateId(aggregateId);
    }
}