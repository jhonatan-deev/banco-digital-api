package br.com.jhonatan.banco_digital.entity;

import br.com.jhonatan.banco_digital.enums.TipoPerfil;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "perfis")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 50, updatable = false)
    private TipoPerfil nome;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    public Perfil(TipoPerfil nome) {
        validarNome(nome);
        this.nome = nome;
        this.criadoEm = LocalDateTime.now();
    }

    private void validarNome(TipoPerfil nome) {
        if (nome == null) {
            throw new IllegalArgumentException("Nome do perfil não pode ser nulo.");
        }
    }
}
