package br.com.jhonatan.banco_digital.service;

import br.com.jhonatan.banco_digital.dto.clienteDTO.ClienteRequestDTO;
import br.com.jhonatan.banco_digital.dto.clienteDTO.ClienteResponseDTO;
import br.com.jhonatan.banco_digital.dto.clienteDTO.ClienteUpdateDTO;
import br.com.jhonatan.banco_digital.entity.Cliente;
import br.com.jhonatan.banco_digital.exception.ClienteNotFoundException;
import br.com.jhonatan.banco_digital.exception.CpfAlreadyExistsException;
import br.com.jhonatan.banco_digital.exception.EmailAlreadyExistsException;
import br.com.jhonatan.banco_digital.mapper.ClienteMapper;
import br.com.jhonatan.banco_digital.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listarAtivos() {
        return clienteRepository.findByAtivoTrueOrderByNomeCompletoAsc()
                .stream()
                .map(clienteMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponseDTO buscar(Long id) {
        return clienteMapper.toDTO(buscarPorId(id));
    }

    @Transactional
    public ClienteResponseDTO criar(ClienteRequestDTO request) {
        validarCpfDisponivel(request.cpf());
        validarEmailDisponivel(request.email());
        Cliente cliente = clienteMapper.toEntity(request);
        return clienteMapper.toDTO(clienteRepository.save(cliente));
    }

    @Transactional
    public ClienteResponseDTO atualizar(Long id, ClienteUpdateDTO request) {
        Cliente cliente = buscarPorId(id);
        if (!cliente.getEmail().equals(request.email())) {
            validarEmailDisponivel(request.email());
        }
        clienteMapper.toUpdate(request, cliente);
        return clienteMapper.toDTO(cliente);
    }

    @Transactional
    public void ativar(Long id) {
        buscarPorId(id).ativar();
    }

    @Transactional
    public void inativar(Long id) {
        buscarPorId(id).inativar();
    }

    private Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com id: " + id));
    }

    private void validarCpfDisponivel(String cpf) {
        if (clienteRepository.existsByCpf(cpf)) {
            throw new CpfAlreadyExistsException("Já existe um cliente cadastrado com o CPF informado.");
        }
    }

    private void validarEmailDisponivel(String email) {
        if (clienteRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Já existe um cliente cadastrado com o e-mail informado.");
        }
    }
}