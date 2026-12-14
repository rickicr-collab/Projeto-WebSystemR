package br.com.rickicr_collab.WebSystemR.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.rickicr_collab.WebSystemR.dto.cliente.ClienteRequestDTO;
import br.com.rickicr_collab.WebSystemR.dto.cliente.ClienteResponseDTO;
import br.com.rickicr_collab.WebSystemR.dto.cliente.EnderecoRequestDTO;
import br.com.rickicr_collab.WebSystemR.entity.Cliente;
import br.com.rickicr_collab.WebSystemR.entity.Endereco;
import br.com.rickicr_collab.WebSystemR.entity.Usuario;
import br.com.rickicr_collab.WebSystemR.exception.ClienteNaoEncontradoException;
import br.com.rickicr_collab.WebSystemR.exception.CpfJaCadastradoException;
import br.com.rickicr_collab.WebSystemR.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Metodo para criar um cliente, associando-o ao usuário autenticado
    public ClienteResponseDTO criarCliente(ClienteRequestDTO dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();
        if (clienteRepository.existsByCpfAndUsuarioId(dto.cpf(), usuario.getId())) {
            throw new CpfJaCadastradoException("CPF já cadastrado: " + dto.cpf());
        }
        EnderecoRequestDTO requestDTO = dto.endereco();
        Cliente cliente = new Cliente(
                dto.nome(), dto.telefone(), dto.cpf(), new Endereco(
                        requestDTO.logradouro(),
                        requestDTO.numero(),
                        requestDTO.complemento(),
                        requestDTO.bairro(),
                        requestDTO.cidade(),
                        requestDTO.estado(),
                        requestDTO.cep()));
        cliente.associarUsuario(usuario);
        Cliente clienteSalvo = clienteRepository.save(cliente);
        return new ClienteResponseDTO(
                clienteSalvo.getId(),
                clienteSalvo.getNome(),
                clienteSalvo.getTelefone(),
                clienteSalvo.getCpf(),
                clienteSalvo.getEndereco());
    }

    // Metodo para buscar um cliente pelo ID, garantindo que ele pertence ao usuário autenticado
    public ClienteResponseDTO buscarClientePorID(long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();
        Cliente cliente = clienteRepository.findByIdAndUsuarioId(id, usuario.getId())
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado com ID: " + id));
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getCpf(),
                cliente.getEndereco());
    }

    // Metodo para listagem de clientes
    public List<ClienteResponseDTO> listarClientes() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();
        List<Cliente> clientes = clienteRepository.findAllByUsuarioId(usuario.getId());
        return clientes.stream()
                .map(cliente -> new ClienteResponseDTO(
                        cliente.getId(),
                        cliente.getNome(),
                        cliente.getTelefone(),
                        cliente.getCpf(),
                        cliente.getEndereco()))
                .toList();
    }

    // Metodo para atualizar um cliente, garantindo que ele pertence ao usuário autenticado
    @Transactional
    public ClienteResponseDTO atualizarCliente(Long id, ClienteRequestDTO dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();
        Cliente cliente = clienteRepository.findByIdAndUsuarioId(id, usuario.getId())
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado com ID: " + id));
        if (!cliente.getCpf().equals(dto.cpf())
                && clienteRepository.existsByCpfAndUsuarioId(dto.cpf(), usuario.getId())) {
            throw new CpfJaCadastradoException("Cpf já cadastrado: " + dto.cpf());
        }
        ;

        EnderecoRequestDTO requestDTO = dto.endereco();

        Endereco endereco = new Endereco(
                requestDTO.logradouro(),
                requestDTO.numero(),
                requestDTO.complemento(),
                requestDTO.bairro(),
                requestDTO.cidade(),
                requestDTO.estado(),
                requestDTO.cep());

        cliente.atualizarDados(dto.nome(), dto.telefone(), dto.cpf(), endereco);

        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getCpf(),
                cliente.getEndereco());
    }

    // Metodo para deletar um cliente, garantindo que ele pertence ao usuário autenticado
    public void deletarCliente(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();
        Cliente cliente = clienteRepository.findByIdAndUsuarioId(id, usuario.getId())
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado com ID: " + id));
        clienteRepository.delete(cliente);
    }

}
