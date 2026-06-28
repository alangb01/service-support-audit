package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Repository;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.mapper.AuditPersistenceMapper;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.repository.AuditReactiveRepository;
import reactor.adapter.rxjava.RxJava3Adapter;

@Repository
@RequiredArgsConstructor
public class AuditRepositoryAdapter implements AuditRepositoryPort {

    private final AuditReactiveRepository repository;
    private final AuditPersistenceMapper mapper;

    @Override
    public Single<Audit> save(Audit audit) {
        return RxJava3Adapter.monoToSingle(
                repository.save(mapper.toDocument(audit))
        ).map(mapper::toDomain);
    }

    @Override
    public Maybe<Audit> findById(String id) {
        return RxJava3Adapter.monoToMaybe(repository.findById(id))
                .map(mapper::toDomain);
    }

    @Override
    public Flowable<Audit> findAll() {
        return RxJava3Adapter.fluxToFlowable(repository.findAll())
                .map(mapper::toDomain);
    }

    @Override
    public Flowable<Audit> findByEventType(String eventType) {
        return RxJava3Adapter.fluxToFlowable(repository.findByEventType(eventType))
                .map(mapper::toDomain);
    }

    @Override
    public Flowable<Audit> findByAggregateId(String aggregateId) {
        return RxJava3Adapter.fluxToFlowable(repository.findByAggregateId(aggregateId))
                .map(mapper::toDomain);
    }

    @Override
    public Completable deleteById(String id) {
        return RxJava3Adapter.monoToCompletable(repository.deleteById(id));
    }
}