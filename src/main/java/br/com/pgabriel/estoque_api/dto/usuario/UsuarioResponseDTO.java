package br.com.pgabriel.estoque_api.dto.usuario;

import br.com.pgabriel.estoque_api.usuario.UsuarioModel;

import java.time.LocalDateTime;
import java.util.UUID;

public record UsuarioResponseDTO(
        UUID id,
        String nome,
        String username,
        String email,
        LocalDateTime dataCriacao,
        boolean ativo
) {

    public static UsuarioResponseDTO from(UsuarioModel usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getDataCriacao(),
                usuario.isAtivo()
        );
    }
}
