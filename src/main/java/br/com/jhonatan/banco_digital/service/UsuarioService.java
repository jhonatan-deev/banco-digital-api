package br.com.jhonatan.banco_digital.service;

import br.com.jhonatan.banco_digital.dto.usuarioDTO.UsuarioRequestDTO;
import br.com.jhonatan.banco_digital.dto.usuarioDTO.UsuarioResponseDTO;
import br.com.jhonatan.banco_digital.entity.Cliente;
import br.com.jhonatan.banco_digital.entity.Perfil;
import br.com.jhonatan.banco_digital.entity.Usuario;
import br.com.jhonatan.banco_digital.enums.TipoPerfil;
import br.com.jhonatan.banco_digital.exception.ClienteNotFoundException;
import br.com.jhonatan.banco_digital.exception.EmailAlreadyExistsException;
import br.com.jhonatan.banco_digital.exception.UsuarioAlreadyExistsException;
import br.com.jhonatan.banco_digital.mapper.UsuarioMapper;
import br.com.jhonatan.banco_digital.repository.ClienteRepository;
import br.com.jhonatan.banco_digital.repository.PerfilRepository;
import br.com.jhonatan.banco_digital.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final PerfilRepository perfilRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponseDTO criar(UsuarioRequestDTO request) {
        Cliente cliente = buscarClientePorId(request.clienteId());
        validarEmailDisponivel(request.email());
        validarClienteSemUsuario(request.clienteId());

        Perfil perfilCliente = buscarPerfilCliente();
        String senhaHash = passwordEncoder.encode(request.senha());

        Usuario usuario = usuarioMapper.toEntity(request, cliente, senhaHash);
        usuario.adicionarPerfil(perfilCliente);

        return usuarioMapper.toDTO(usuarioRepository.save(usuario));
    }

    private Cliente buscarClientePorId(Long clienteId) {
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ClienteNotFoundException(
                        "Cliente não encontrado com id: " + clienteId
                ));
    }

    private void validarEmailDisponivel(String email) {
        String emailNormalizado = email.trim().toLowerCase();
        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new EmailAlreadyExistsException(
                    "Já existe um usuário cadastrado com o e-mail informado."
            );
        }
    }

    private void validarClienteSemUsuario(Long clienteId) {
        if (usuarioRepository.existsByClienteId(clienteId)) {
            throw new UsuarioAlreadyExistsException(
                    "Já existe um usuário cadastrado para o cliente informado."
            );
        }
    }

    private Perfil buscarPerfilCliente() {
        return perfilRepository.findByNome(TipoPerfil.ROLE_CLIENTE)
                .orElseThrow(() -> new IllegalStateException(
                        "Perfil ROLE_CLIENTE não encontrado."
                ));
    }
}
