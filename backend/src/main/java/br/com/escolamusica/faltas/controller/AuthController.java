package br.com.escolamusica.faltas.controller;

import br.com.escolamusica.faltas.dto.LoginRequest;
import br.com.escolamusica.faltas.dto.LoginResponse;
import br.com.escolamusica.faltas.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}

