package br.com.jhonatan.banco_digital.repository;

import br.com.jhonatan.banco_digital.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);

    boolean existsByClienteId(Long clienteId);
}
