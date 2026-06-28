package pe.nom.charlygastelo.app.auditservice.domain.port;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;

public interface AuditRepositoryPort {

    Single<Audit> save(Audit audit);

    Maybe<Audit> findById(String id);

    Flowable<Audit> findAll();

    Flowable<Audit> findByEventType(String eventType);

    Flowable<Audit> findByAggregateId(String aggregateId);

    Completable deleteById(String id);
}