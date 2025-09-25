package com.example.javaspring_authorization_repository.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.javaspring_authorization_repository.model.Usuario;
import com.example.javaspring_authorization_repository.security.JwtUtil;
import com.example.javaspring_authorization_repository.services.UsuarioService;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private final UsuarioService usuarioService;

    public AuthController (UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        String rawPassword = request.get("password");
        String encodedPassword = passwordEncoder.encode(rawPassword);
        
        Usuario usuario = usuarioService.registrarUsuario(request.get("username"), encodedPassword);
        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        Optional<Usuario> usuario = usuarioService.buscarPorUsername(request.get("username"));

        if (usuario.isPresent() && passwordEncoder.matches(request.get("password"), usuario.get().getPassword())){
            String token = JwtUtil.generateToken(usuario.get().getUsername());
            return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(401).body("Credênciais invalidas.");
    }
    
    
}
