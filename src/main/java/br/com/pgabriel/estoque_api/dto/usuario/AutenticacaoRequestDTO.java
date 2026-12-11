package br.com.pgabriel.estoque_api.dto.usuario;
import jakarta.validation.constraints.NotBlank;

public record AutenticacaoRequestDTO(

        @NotBlank
        String username,

        @NotBlank
        String senha

) {}
