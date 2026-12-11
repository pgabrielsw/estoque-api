package br.com.pgabriel.estoque_api.usuario;

import br.com.pgabriel.estoque_api.dto.response.ApiResponse;
import br.com.pgabriel.estoque_api.dto.usuario.UsuarioRequestDTO;
import br.com.pgabriel.estoque_api.dto.usuario.UsuarioResponseDTO;
import br.com.pgabriel.estoque_api.exception.CodigoSucesso;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> cadastrarUsuario(
            @RequestBody @Valid UsuarioRequestDTO dados
    ) {

        UsuarioResponseDTO usuario = usuarioService.cadastrarUsuario(dados);

        var response = new ApiResponse<>(
                true,
                CodigoSucesso.USR001.getCodigo(),
                CodigoSucesso.USR001.getMensagem(),
                usuario
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}