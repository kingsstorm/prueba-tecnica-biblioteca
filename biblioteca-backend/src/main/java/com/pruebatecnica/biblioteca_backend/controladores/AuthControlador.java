package com.pruebatecnica.biblioteca_backend.controladores;

import com.pruebatecnica.biblioteca_backend.dto.AuthResponse;
import com.pruebatecnica.biblioteca_backend.dto.LoginRequest;
import com.pruebatecnica.biblioteca_backend.servicios.AuthServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthControlador {

    private final AuthServicio authServicio;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = authServicio.login(request);
        return ResponseEntity.ok(response);
    }
}