package pe.nom.charlygastelo.app.auditservice.application.usecase;

import io.reactivex.rxjava3.core.Maybe;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.auditservice.domain.exception.AuditNotFoundException;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class GetAuditUseCase {

    private final AuditRepositoryPort repository;

    public Maybe<Audit> byId(String id) {
        log.info("Searching audit by id={}", id);

        return repository.findById(id)
                .switchIfEmpty(Maybe.error(
                        new AuditNotFoundException("Audit not found: " + id)
                ))
                .doOnSuccess(audit ->
                        log.info("Audit found. id={}, eventType={}",
                                audit.id(), audit.eventType()))
                .doOnError(error ->
                        log.error("Error searching audit. id={}, reason={}",
                                id, error.getMessage(), error));
    }
}