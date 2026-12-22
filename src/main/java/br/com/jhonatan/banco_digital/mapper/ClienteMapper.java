package br.com.jhonatan.banco_digital.mapper;

import br.com.jhonatan.banco_digital.dto.clienteDTO.ClienteRequestDTO;
import br.com.jhonatan.banco_digital.dto.clienteDTO.ClienteResponseDTO;
import br.com.jhonatan.banco_digital.dto.clienteDTO.ClienteUpdateDTO;
import br.com.jhonatan.banco_digital.entity.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequestDTO clienteRequestDTO) {
        return new Cliente(
                clienteRequestDTO.nomeCompleto(),
                clienteRequestDTO.cpf(),
                clienteRequestDTO.email(),
                clienteRequestDTO.telefone(),
                clienteRequestDTO.dataNascimento()
        );
    }

    public ClienteResponseDTO toDTO(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNomeCompleto(),
                cliente.getCpf(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getDataNascimento(),
                cliente.isAtivo(),
                cliente.getCriadoEm()
        );
    }

    public void toUpdate(ClienteUpdateDTO clienteUpdateDTO, Cliente cliente) {
        cliente.alterarNomeCompleto(clienteUpdateDTO.nomeCompleto());
        cliente.alterarEmail(clienteUpdateDTO.email());
        cliente.alterarTelefone(clienteUpdateDTO.telefone());
    }
}