package br.com.jhonatan.banco_digital.entity;

import br.com.jhonatan.banco_digital.enums.TipoPerfil;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "usuarios")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "senha_hash", nullable = false, length = 100)
    private String senhaHash;

    @Column(nullable = false)
    private boolean ativo;

    @Column(name = "tentativas_falhas_login", nullable = false)
    private int tentativasFalhasLogin;

    @Column(name = "bloqueado_ate")
    private LocalDateTime bloqueadoAte;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false, unique = true, updatable = false)
    private Cliente cliente;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "usuarios_perfis",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "perfil_id")
    )
    private Set<Perfil> perfis = new HashSet<>();

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    public Usuario(String email, String senhaHash, Cliente cliente) {
        validarEmail(email);
        validarSenhaHash(senhaHash);
        validarCliente(cliente);
        this.email = normalizarEmail(email);
        this.senhaHash = senhaHash;
        this.cliente = cliente;
        this.ativo = true;
        this.tentativasFalhasLogin = 0;
        this.bloqueadoAte = null;
        this.criadoEm = LocalDateTime.now();
    }

    public Set<Perfil> getPerfis() {
        return Collections.unmodifiableSet(perfis);
    }

    public void adicionarPerfil(Perfil perfil) {
        if (perfil == null) {
            throw new IllegalArgumentException("Perfil não pode ser nulo.");
        }
        if (!possuiPerfil(perfil.getNome())) {
            this.perfis.add(perfil);
        }
    }

    public void removerPerfil(Perfil perfil) {
        if (perfil == null) {
            throw new IllegalArgumentException("Perfil não pode ser nulo.");
        }
        this.perfis.removeIf(p -> p.getNome() == perfil.getNome());
    }

    public boolean possuiPerfil(TipoPerfil tipoPerfil) {
        if (tipoPerfil == null) {
            throw new IllegalArgumentException("Tipo de perfil não pode ser nulo.");
        }
        return perfis.stream()
                .anyMatch(perfil -> perfil.getNome() == tipoPerfil);
    }

    public void ativar() {
        this.ativo = true;
    }

    public void inativar() {
        this.ativo = false;
    }

    public void alterarEmail(String novoEmail) {
        validarEmail(novoEmail);
        this.email = normalizarEmail(novoEmail);
    }

    public void alterarSenhaHash(String novaSenhaHash) {
        validarSenhaHash(novaSenhaHash);
        this.senhaHash = novaSenhaHash;
    }

    public void registrarTentativaFalhaLogin() {
        this.tentativasFalhasLogin++;
    }

    public void bloquearAte(LocalDateTime bloqueadoAte) {
        if (bloqueadoAte == null || !bloqueadoAte.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Data de bloqueio do usuário deve estar no futuro.");
        }
        this.bloqueadoAte = bloqueadoAte;
    }

    public void registrarLoginComSucesso() {
        this.tentativasFalhasLogin = 0;
        this.bloqueadoAte = null;
    }

    public boolean estaBloqueado() {
        return bloqueadoAte != null && bloqueadoAte.isAfter(LocalDateTime.now());
    }

    private void validarEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail do usuário é inválido.");
        }
    }

    private void validarSenhaHash(String senhaHash) {
        if (senhaHash == null || senhaHash.isBlank()) {
            throw new IllegalArgumentException("Senha do usuário não pode ser nula ou vazia.");
        }
    }

    private void validarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Usuário deve estar vinculado a um cliente.");
        }
    }

    private String normalizarEmail(String email) {
        return email.trim().toLowerCase();
    }
}
