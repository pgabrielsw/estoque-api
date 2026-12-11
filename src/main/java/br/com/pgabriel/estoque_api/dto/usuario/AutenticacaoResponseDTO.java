package br.com.pgabriel.estoque_api.dto.usuario;

public record AutenticacaoResponseDTO(
        String token,
        String tipo,
        Long expiracao
) {}