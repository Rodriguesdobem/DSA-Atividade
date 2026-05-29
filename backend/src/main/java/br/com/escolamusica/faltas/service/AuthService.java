package br.com.escolamusica.faltas.service;

import br.com.escolamusica.faltas.dto.LoginRequest;
import br.com.escolamusica.faltas.dto.LoginResponse;
import br.com.escolamusica.faltas.repository.UsuarioRepository;
import br.com.escolamusica.faltas.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, UsuarioRepository usuarioRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.email(), request.senha())
        );

        var usuario = usuarioRepository.findByEmail(request.email())
            .orElseThrow(() -> new IllegalArgumentException("Usuario nao encontrado"));

        return new LoginResponse(jwtService.gerarToken(usuario), usuario.getNome(), usuario.getRole().name());
    }
}

