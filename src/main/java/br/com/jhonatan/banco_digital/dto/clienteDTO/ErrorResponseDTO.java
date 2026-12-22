package br.com.jhonatan.banco_digital.dto.clienteDTO;

import java.time.LocalDateTime;

public record ErrorResponseDTO(
        int status,
        String message,
        LocalDateTime timestamp
) {
}