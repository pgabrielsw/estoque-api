package br.com.pgabriel.estoque_api.usuario;

import br.com.pgabriel.estoque_api.dto.usuario.UsuarioRequestDTO;
import br.com.pgabriel.estoque_api.dto.usuario.UsuarioResponseDTO;
import br.com.pgabriel.estoque_api.exception.CodigoErro;
import br.com.pgabriel.estoque_api.exception.RegraNegocioException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dados) {

        if (usuarioRepository.existsByUsername(dados.username())) {
            throw new RegraNegocioException(CodigoErro.USR01);
        }

        if (usuarioRepository.existsByEmail(dados.email())) {
            throw new RegraNegocioException(CodigoErro.USR02);
        }

        UsuarioModel usuario = new UsuarioModel();

        usuario.setNome(dados.nome());
        usuario.setUsername(dados.username());
        usuario.setEmail(dados.email());

        // Criptografar a senha antes de salvar no banco de dados
        usuario.setSenha(passwordEncoder.encode(dados.senha()));
        usuario.setAtivo(true);
        UsuarioModel usuarioSalvo = usuarioRepository.save(usuario);
        return UsuarioResponseDTO.from(usuarioSalvo);
    }
}