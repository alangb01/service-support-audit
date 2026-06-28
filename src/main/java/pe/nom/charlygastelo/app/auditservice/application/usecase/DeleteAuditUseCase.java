package pe.nom.charlygastelo.app.auditservice.application.usecase;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.auditservice.domain.exception.AuditNotFoundException;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;

@Slf4j
@RequiredArgsConstructor
public class DeleteAuditUseCase {

    private final AuditRepositoryPort repository;

    public Completable execute(String id) {
        log.info("Deleting audit record. id={}", id);

        return repository.findById(id)
                .switchIfEmpty(Single.error(
                        new AuditNotFoundException("Audit not found: " + id)
                ))
                .flatMapCompletable(audit ->
                        repository.deleteById(id)
                )
                .doOnComplete(() ->
                        log.info("Audit record deleted. id={}", id))
                .doOnError(error ->
                        log.error("Error deleting audit record. id={}, reason={}",
                                id, error.getMessage(), error));
    }
}