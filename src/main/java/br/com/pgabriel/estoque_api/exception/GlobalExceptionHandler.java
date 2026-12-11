package br.com.pgabriel.estoque_api.exception;

import br.com.pgabriel.estoque_api.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ApiResponse<Void>> tratarRegraNegocio(
            RegraNegocioException exception) {

        var response = new ApiResponse<Void>(
                false,
                exception.getCodigoErro().getCodigo(),
                exception.getMessage(),
                null
        );

        return ResponseEntity
                .status(exception.getCodigoErro().getStatusCode())
                .body(response);
    }
}
