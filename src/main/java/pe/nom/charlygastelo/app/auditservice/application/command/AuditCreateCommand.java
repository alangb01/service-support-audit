package pe.nom.charlygastelo.app.auditservice.application.command;

public record AuditCreateCommand (
        String eventId,
        String eventType,
        String source,
        String occurredAt,
        String correlationId,
        String data
) {
}
