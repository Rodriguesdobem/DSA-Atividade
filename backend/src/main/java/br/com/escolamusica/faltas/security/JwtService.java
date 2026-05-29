package br.com.escolamusica.faltas.security;

import br.com.escolamusica.faltas.entity.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    @Value("${api.security.jwt.secret}")
    private String secret;

    @Value("${api.security.jwt.expiration-hours}")
    private long expirationHours;

    public String gerarToken(Usuario usuario) {
        Instant agora = Instant.now();
        return Jwts.builder()
            .subject(usuario.getEmail())
            .claim("nome", usuario.getNome())
            .claim("role", usuario.getRole().name())
            .issuedAt(Date.from(agora))
            .expiration(Date.from(agora.plus(expirationHours, ChronoUnit.HOURS)))
            .signWith(getKey())
            .compact();
    }

    public String getEmail(String token) {
        return Jwts.parser()
            .verifyWith(getKey())
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    }

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
}

