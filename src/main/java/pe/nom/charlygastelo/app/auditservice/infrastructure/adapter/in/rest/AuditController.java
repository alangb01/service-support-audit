package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.auditservice.application.usecase.DeleteAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.application.usecase.GetAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.application.usecase.ListAuditsUseCase;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest.mapper.AuditRestMapper;
import pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.rest.response.AuditResponse;

@RestController
@RequestMapping("/api/audits")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
public class AuditController {

    private final GetAuditUseCase getUseCase;
    private final ListAuditsUseCase listUseCase;
    private final DeleteAuditUseCase deleteUseCase;
    private final AuditRestMapper mapper;

    @GetMapping("/{id}")
    public Single<AuditResponse> findById(@PathVariable String id) {
        return getUseCase.byId(id)
                .map(mapper::toResponse)
                .toSingle();
    }

    @GetMapping
    public Flowable<AuditResponse> findAll() {
        return listUseCase.all()
                .map(mapper::toResponse);
    }

    @GetMapping("/event-type/{eventType}")
    public Flowable<AuditResponse> findByEventType(@PathVariable String eventType) {
        return listUseCase.byEventType(eventType)
                .map(mapper::toResponse);
    }

    @GetMapping("/aggregate/{aggregateId}")
    public Flowable<AuditResponse> findByAggregateId(@PathVariable String aggregateId) {
        return listUseCase.byAggregateId(aggregateId)
                .map(mapper::toResponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Completable delete(@PathVariable String id) {
        return deleteUseCase.execute(id);
    }
}