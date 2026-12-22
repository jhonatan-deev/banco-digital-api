package br.com.jhonatan.banco_digital.dto.usuarioDTO;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        Long clienteId,
        String email,
        boolean ativo,
        LocalDateTime criadoEm
) {
}
