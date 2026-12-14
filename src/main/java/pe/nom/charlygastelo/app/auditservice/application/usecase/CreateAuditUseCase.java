package pe.nom.charlygastelo.app.auditservice.application.usecase;

import java.time.Instant;
import java.time.LocalDateTime;

import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.auditservice.application.command.AuditCreateCommand;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class CreateAuditUseCase {

    private final AuditRepositoryPort repository;

    public Single<Audit> execute(AuditCreateCommand cmd) {
        log.info("Creating audit record. eventType={}, source={}, aggregateId={}",
                cmd.eventType(),
                cmd.source(),
                cmd.correlationId());

        Audit newAudit = toDomain(cmd);

        return repository.save(newAudit)
                .doOnSuccess(saved ->
                        log.info("Audit record saved. auditId={}, eventType={}",
                                saved.id(),
                                saved.eventType()))
                .doOnError(error ->
                        log.error("Error saving audit record. eventType={}, reason={}",
                                cmd.eventType(),
                                error.getMessage(),
                                error));
    }

    private Audit toDomain(AuditCreateCommand cmd) {
        return new Audit(
                null,
                cmd.eventId(),
                cmd.eventType(),
                cmd.source(),
                cmd.correlationId(),

                cmd.data(),
                Instant.parse(cmd.occurredAt()),
                null
        );
    }
}