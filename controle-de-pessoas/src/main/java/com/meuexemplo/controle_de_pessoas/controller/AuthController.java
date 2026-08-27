package com.meuexemplo.controle_de_pessoas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meuexemplo.controle_de_pessoas.dto.AuthResponse;
import com.meuexemplo.controle_de_pessoas.dto.LoginRequest;
import com.meuexemplo.controle_de_pessoas.dto.RegisterRequest;
import com.meuexemplo.controle_de_pessoas.model.Usuario;
import com.meuexemplo.controle_de_pessoas.repository.UsuarioRepository;
import com.meuexemplo.controle_de_pessoas.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        Usuario user = new Usuario();
        user.setNome(request.getNome());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        repository.save(user);
        
        String jwtToken = jwtService.gerarToken(user);
        AuthResponse response = new AuthResponse();
        response.setToken(jwtToken);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        
        Usuario user = repository.findByEmail(request.getEmail())
                .orElseThrow();
                
        String jwtToken = jwtService.gerarToken(user);
        AuthResponse response = new AuthResponse();
        response.setToken(jwtToken);
        return ResponseEntity.ok(response);
    }
}
