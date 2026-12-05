package br.com.jhonatan.banco_digital.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_completo", nullable = false, length = 150)
    private String nomeCompleto;

    @Column(nullable = false, unique = true, length = 11, updatable = false)
    private String cpf;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 11)
    private String telefone;

    @Column(name = "data_nascimento", nullable = false, updatable = false)
    private LocalDate dataNascimento;

    @Column(nullable = false)
    private boolean ativo;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    public Cliente(String nomeCompleto, String cpf, String email, String telefone, LocalDate dataNascimento) {
        validarNomeCompleto(nomeCompleto);
        validarCpf(cpf);
        validarEmail(email);
        validarTelefone(telefone);
        validarDataNascimento(dataNascimento);
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.ativo = true;
        this.criadoEm = LocalDateTime.now();
    }

    public void ativar() {
        this.ativo = true;
    }

    public void inativar() {
        this.ativo = false;
    }

    public void alterarNomeCompleto(String novoNomeCompleto) {
        validarNomeCompleto(novoNomeCompleto);
        this.nomeCompleto = novoNomeCompleto;
    }

    public void alterarEmail(String novoEmail) {
        validarEmail(novoEmail);
        this.email = novoEmail;
    }

    public void alterarTelefone(String novoTelefone) {
        validarTelefone(novoTelefone);
        this.telefone = novoTelefone;
    }

    private void validarNomeCompleto(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("Nome completo do cliente não pode ser nulo ou vazio.");
        }
    }

    private void validarCpf(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF do cliente deve conter 11 dígitos numéricos.");
        }
    }

    private void validarEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail do cliente é inválido.");
        }
    }

    private void validarTelefone(String telefone) {
        if (telefone == null || !telefone.matches("\\d{10,11}")) {
            throw new IllegalArgumentException("Telefone do cliente deve conter 10 ou 11 dígitos numéricos.");
        }
    }

    private void validarDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null || !dataNascimento.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento do cliente deve estar no passado.");
        }
    }
}