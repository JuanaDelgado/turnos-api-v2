package com.juana.turnos_api.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String mensaje,
        Map<String, String> errores
) {
}
