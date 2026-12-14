package br.com.rickicr_collab.WebSystemR.dto.cliente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ClienteRequestDTO(
    @NotBlank(message = "O campo nome não pode ser nulo ou vazio")
    String nome,

    @Pattern(
        regexp = "\\(\\d{2}\\) \\d{4,5}-\\d{4}",
        message = "O campo telefone deve estar no formato (XX) XXXXX-XXXX"
    )
    String telefone,

    @NotBlank(message = "O campo cpf não pode ser nulo ou vazio")
    @Pattern(
        regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}",
        message = "O campo cpf deve estar no formato XXX.XXX.XXX-XX"
    )
    String cpf,

    @NotNull(message = "O campo endereco é obrigatório")
    @Valid
    EnderecoRequestDTO endereco
) {}
