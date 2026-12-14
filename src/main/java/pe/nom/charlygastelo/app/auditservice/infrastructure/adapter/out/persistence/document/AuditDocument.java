package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.out.persistence.document;

import java.time.Instant;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "audits")
public class AuditDocument {

    @Id
    private String id;

    private String eventId;
    private String eventType;
    private String source;
    private String aggregateId;
    private String payload;
    private Instant occurredAt;
    private Instant createdAt;
}