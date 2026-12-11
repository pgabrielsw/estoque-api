package br.com.pgabriel.estoque_api.auth;

import br.com.pgabriel.estoque_api.dto.usuario.AutenticacaoRequestDTO;
import br.com.pgabriel.estoque_api.dto.usuario.AutenticacaoResponseDTO;
import br.com.pgabriel.estoque_api.security.TokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthService(
            AuthenticationManager authenticationManager,
            TokenService tokenService
    ) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    public AutenticacaoResponseDTO autenticar(AutenticacaoRequestDTO dados) {

        var authenticationToken = new UsernamePasswordAuthenticationToken(
                dados.username(),
                dados.senha()
        );

        var authentication = authenticationManager.authenticate(authenticationToken);

        var usuario = (org.springframework.security.core.userdetails.UserDetails)
                authentication.getPrincipal();

        String token = tokenService.gerarToken(
                // Vamos recuperar a entidade no próximo ajuste.
                null
        );

        return new AutenticacaoResponseDTO(token, "Bearer", 7200L);
    }
}