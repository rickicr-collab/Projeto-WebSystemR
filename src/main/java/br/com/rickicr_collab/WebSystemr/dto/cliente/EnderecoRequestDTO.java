package br.com.rickicr_collab.WebSystemR.dto.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record EnderecoRequestDTO(
    @NotBlank(message = "O campo logradouro não pode ser nulo ou vazio")
    String logradouro,

    @NotBlank(message = "O campo número não pode ser nulo ou vazio")
    String numero,

    String complemento,

    @NotBlank(message = "O campo bairro não pode ser nulo ou vazio")
    String bairro,

    @NotBlank(message = "O campo cidade não pode ser nulo ou vazio")
    String cidade,

    @NotBlank(message = "O campo estado não pode ser nulo ou vazio")
    @Pattern(
        regexp = "[A-Z]{2}",
        message = "O campo estado deve estar no formato XX com apenas duas letras maiúsculas"
    )
    String estado,

    @NotBlank(message = "O campo cep não pode ser nulo ou vazio")
    @Pattern(
        regexp = "\\d{5}-\\d{3}",
        message = "O campo cep deve estar no formato XXXXX-XXX"
    )
    String cep
) {}
