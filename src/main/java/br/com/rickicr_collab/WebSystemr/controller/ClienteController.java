package br.com.rickicr_collab.WebSystemR.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.rickicr_collab.WebSystemR.dto.cliente.ClienteRequestDTO;
import br.com.rickicr_collab.WebSystemR.dto.cliente.ClienteResponseDTO;
import br.com.rickicr_collab.WebSystemR.service.ClienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // Endpoint para criar um cliente, associando-o ao usuário autenticado
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> criarCliente(@RequestBody @Valid ClienteRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.criarCliente(dto));
    }

    // Endpoint para buscar um cliente pelo ID, garantindo que ele pertence ao usuário autenticado
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscarClientePorID(@PathVariable long id) {
        var cliente = clienteService.buscarClientePorID(id);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }

    // Endpoint para listar todos os clientes do usuário autenticado
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes() {
        var clientes = clienteService.listarClientes();
        return ResponseEntity.status(HttpStatus.OK).body(clientes);
    }

    // Endpoint para atualizar um cliente pelo ID, garantindo que ele pertence ao usuário autenticado
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizarCliente(@PathVariable long id,
            @RequestBody @Valid ClienteRequestDTO dto) {
        var clienteAtualizado = clienteService.atualizarCliente(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(clienteAtualizado);
    }

    // deletando umm cliente pelo ID, garantindo que ele pertence ao usuário autenticado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
        clienteService.deletarCliente(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
