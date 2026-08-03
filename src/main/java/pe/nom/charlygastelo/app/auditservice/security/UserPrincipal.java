package pe.nom.charlygastelo.app.auditservice.security;

import java.util.List;

public record UserPrincipal(
        String userId,
        String customerId,
        List<String> roles
) {
}