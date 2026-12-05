package br.com.jhonatan.banco_digital.dto;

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