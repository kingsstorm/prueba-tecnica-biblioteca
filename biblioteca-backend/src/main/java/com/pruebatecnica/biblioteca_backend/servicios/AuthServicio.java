package com.pruebatecnica.biblioteca_backend.servicios;

import com.pruebatecnica.biblioteca_backend.dto.AuthResponse;
import com.pruebatecnica.biblioteca_backend.dto.LoginRequest;
import com.pruebatecnica.biblioteca_backend.persistencia.repositorios.UsuarioRepositorio;
import com.pruebatecnica.biblioteca_backend.seguridad.JwtServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServicio {

    private final AuthenticationManager authenticationManager;
    private final JwtServicio jwtUtil;
    private final UsuarioRepositorio usuarioRepositorio;


    public AuthResponse login(LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String jwt = jwtUtil.generarToken(userDetails);

            var usuario = usuarioRepositorio.findByUsername(request.getUsername())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            return new AuthResponse(jwt, usuario.getUsername(), usuario.getNombre(), usuario.getRoles());
        } catch (Exception e) {
            e.printStackTrace(); // Log completo del error
            throw e;
        }
    }

}