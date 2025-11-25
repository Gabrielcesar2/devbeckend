package br.unipar.backend.controleestoque.dto;

import jakarta.validation.constraints.NotBlank;


public record DadosAutenticacaoDTO(

        @NotBlank(message = "O username é obrigatório")
        String username,

        @NotBlank(message = "A passwor é obrigatória")
        String password

) {}