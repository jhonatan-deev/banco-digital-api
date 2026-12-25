package br.com.jhonatan.banco_digital.repository;

import br.com.jhonatan.banco_digital.entity.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {
}
