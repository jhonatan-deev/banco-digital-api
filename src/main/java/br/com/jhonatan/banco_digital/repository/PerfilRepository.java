package br.com.jhonatan.banco_digital.repository;

import br.com.jhonatan.banco_digital.entity.Perfil;
import br.com.jhonatan.banco_digital.enums.TipoPerfil;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    Optional<Perfil> findByNome(TipoPerfil nome);
}
