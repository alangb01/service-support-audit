package pe.nom.charlygastelo.app.auditservice.infrastructure.adapter.in.event;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import pe.nom.charlygastelo.app.auditservice.domain.model.Audit;
//
//@Component
//@RequiredArgsConstructor
//public class AuditEventMapper {
//
//    private final ObjectMapper objectMapper;
//
//    public Audit toAudit(SpecificRecordBase event) {
//        return new Audit(
//                null,
//                value(event, "eventId"),
//                value(event, "eventType"),
//                value(event, "source"),
//                resolveAggregateId(event),
//                toJson(event),
//                toDateTime(value(event, "occurredAt")),
//                LocalDateTime.now()
//        );
//    }
//
//    private String resolveAggregateId(SpecificRecordBase event) {
//        String[] candidates = {
//                "customerId",
//                "accountId",
//                "cardId",
//                "creditId",
//                "transactionId",
//                "movementId",
//                "notificationId"
//        };
//
//        for (String candidate : candidates) {
//            String value = value(event, candidate);
//
//            if (!value.isBlank()) {
//                return value;
//            }
//        }
//
//        return "";
//    }
//
//    private String value(SpecificRecordBase event, String fieldName) {
//        try {
//            Object value = event.get(event.getSchema().getField(fieldName).pos());
//            return value == null ? "" : value.toString();
//        }
//        catch (Exception e) {
//            return "";
//        }
//    }
//
//    private String toJson(SpecificRecordBase event) {
//        try {
//            return objectMapper.writeValueAsString(event);
//        }
//        catch (Exception e) {
//            return "{}";
//        }
//    }
//
//    private LocalDateTime toDateTime(String value) {
//        try {
//            return Instant.parse(value)
//                    .atZone(ZoneId.systemDefault())
//                    .toLocalDateTime();
//        }
//        catch (Exception e) {
//            return LocalDateTime.now();
//        }
//    }
//}