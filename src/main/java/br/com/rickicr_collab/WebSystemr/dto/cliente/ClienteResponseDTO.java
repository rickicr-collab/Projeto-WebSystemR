package br.com.rickicr_collab.WebSystemR.dto.cliente;

import br.com.rickicr_collab.WebSystemR.entity.Endereco;


public record ClienteResponseDTO(
    Long id,
    String nome,
    String telefone,
    String cpf,
    Endereco endereco
) {}
