package pe.nom.charlygastelo.app.auditservice.application.usecase;

import java.time.LocalDateTime;

import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class CreateAuditUseCase {

    private final AuditRepositoryPort repository;

    public Single<Audit> execute(Audit audit) {
        log.info("Creating audit record. eventType={}, source={}, aggregateId={}",
                audit.eventType(),
                audit.source(),
                audit.aggregateId());

        Audit newAudit = new Audit(
                audit.id(),
                audit.eventId(),
                audit.eventType(),
                audit.source(),
                audit.aggregateId(),
                audit.payload(),
                audit.occurredAt(),
                LocalDateTime.now()
        );

        return repository.save(newAudit)
                .doOnSuccess(saved ->
                        log.info("Audit record saved. auditId={}, eventType={}",
                                saved.id(),
                                saved.eventType()))
                .doOnError(error ->
                        log.error("Error saving audit record. eventType={}, reason={}",
                                audit.eventType(),
                                error.getMessage(),
                                error));
    }
}