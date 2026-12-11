package br.com.pgabriel.estoque_api.dto.response;

public record ApiResponse<T>(
        boolean success,
        String code,
        String message,
        T data
) {
}