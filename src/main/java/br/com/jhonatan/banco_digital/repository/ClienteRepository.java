package br.com.jhonatan.banco_digital.repository;

import br.com.jhonatan.banco_digital.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

    List<Cliente> findByAtivoTrueOrderByNomeCompletoAsc();
}