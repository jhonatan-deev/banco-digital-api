package br.com.jhonatan.banco_digital.mapper;

import br.com.jhonatan.banco_digital.dto.usuarioDTO.UsuarioRequestDTO;
import br.com.jhonatan.banco_digital.dto.usuarioDTO.UsuarioResponseDTO;
import br.com.jhonatan.banco_digital.dto.usuarioDTO.UsuarioUpdateDTO;
import br.com.jhonatan.banco_digital.entity.Cliente;
import br.com.jhonatan.banco_digital.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO usuarioRequestDTO, Cliente cliente, String senhaHash) {
        return new Usuario(
                usuarioRequestDTO.email(),
                senhaHash,
                cliente
        );
    }

    public UsuarioResponseDTO toDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getCliente().getId(),
                usuario.getEmail(),
                usuario.isAtivo(),
                usuario.getCriadoEm()
        );
    }

    public void toUpdate(UsuarioUpdateDTO usuarioUpdateDTO, Usuario usuario) {
        usuario.alterarEmail(usuarioUpdateDTO.email());
    }
}