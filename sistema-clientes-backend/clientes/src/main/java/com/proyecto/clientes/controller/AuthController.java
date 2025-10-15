package com.proyecto.clientes.controller;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import com.proyecto.clientes.config.JwtService;
record LoginRequest(String username, String password) {}
record TokenResponse(String tokenType, String accessToken, long expiresIn) {}

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    @Value("${security.jwt.expiration-minutes}")
    private long expirationMinutes;

    public AuthController(AuthenticationManager authenticationManager,
                          UserDetailsService userDetailsService,
                          JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        var user = userDetailsService.loadUserByUsername(request.username());
        var token = jwtService.generateToken(user);
        long expiresInSeconds = 60L * expirationMinutes;
        return ResponseEntity.ok(new TokenResponse("Bearer", token, expiresInSeconds));
    }
}

