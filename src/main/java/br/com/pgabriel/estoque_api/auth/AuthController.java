package br.com.pgabriel.estoque_api.auth;

import br.com.pgabriel.estoque_api.dto.response.ApiResponse;
import br.com.pgabriel.estoque_api.dto.usuario.AutenticacaoRequestDTO;
import br.com.pgabriel.estoque_api.dto.usuario.AutenticacaoResponseDTO;
import br.com.pgabriel.estoque_api.exception.CodigoSucesso;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AutenticacaoResponseDTO>> autenticar(
            @RequestBody @Valid AutenticacaoRequestDTO dados) {

        var autenticacao = authService.autenticar(dados);

        var response = new ApiResponse<>(
                true,
                CodigoSucesso.AUTH001.getCodigo(),
                CodigoSucesso.AUTH001.getMensagem(),
                autenticacao
        );

        return ResponseEntity.ok(response);
    }
}