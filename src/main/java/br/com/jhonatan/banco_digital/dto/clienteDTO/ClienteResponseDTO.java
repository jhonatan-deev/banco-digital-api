package br.com.jhonatan.banco_digital.dto.clienteDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ClienteResponseDTO(
        Long id,
        String nomeCompleto,
        String cpf,
        String email,
        String telefone,
        LocalDate dataNascimento,
        boolean ativo,
        LocalDateTime criadoEm
) {
}