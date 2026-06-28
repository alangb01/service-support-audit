package pe.nom.charlygastelo.app.auditservice.domain.exception;

public class AuditNotFoundException extends RuntimeException {
    public AuditNotFoundException(String message) {
        super(message);
    }
}
