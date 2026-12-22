package br.com.jhonatan.banco_digital.dto.usuarioDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioUpdateDTO(
        @NotBlank
        @Email
        @Size(max = 150)
        String email
) {
}
