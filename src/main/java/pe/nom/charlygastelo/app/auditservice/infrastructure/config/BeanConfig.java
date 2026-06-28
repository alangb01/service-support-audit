package pe.nom.charlygastelo.app.auditservice.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import pe.nom.charlygastelo.app.auditservice.application.usecase.CreateAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.application.usecase.DeleteAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.application.usecase.GetAuditUseCase;
import pe.nom.charlygastelo.app.auditservice.application.usecase.ListAuditsUseCase;
import pe.nom.charlygastelo.app.auditservice.domain.port.AuditRepositoryPort;

@Configuration
public class BeanConfig {

    @Bean
    public CreateAuditUseCase createAuditUseCase(
            AuditRepositoryPort repository) {

        return new CreateAuditUseCase(repository);
    }

    @Bean
    public GetAuditUseCase getAuditUseCase(
            AuditRepositoryPort repository) {

        return new GetAuditUseCase(repository);
    }

    @Bean
    public ListAuditsUseCase listAuditsUseCase(
            AuditRepositoryPort repository) {

        return new ListAuditsUseCase(repository);
    }

    @Bean
    public DeleteAuditUseCase deleteAuditUseCase(
            AuditRepositoryPort repository) {

        return new DeleteAuditUseCase(repository);
    }

}