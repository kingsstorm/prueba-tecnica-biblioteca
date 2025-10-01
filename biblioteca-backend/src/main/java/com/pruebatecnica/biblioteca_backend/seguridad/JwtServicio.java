package com.pruebatecnica.biblioteca_backend.seguridad;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
@RequiredArgsConstructor
public class JwtServicio {

    @Value("${security.jwt.expiracion_en_minutos}")
    private long EXPIRACION_EN_MINUTOS;

    @Value("${security.jwt.llave_secreta}")
    private String LLAVE_SECRETA;

    /**
     * Función para generar el JWT.
     * @param user Usuario para generar el token.
     * @param extraClaims Claims opcionales para añadir al Payload
     * @return Token Generado (JWT).
     */
    public String generarToken(UserDetails user, Map<String, Object> extraClaims) {
        Date fechaEmision = new Date(System.currentTimeMillis());
        Date fechaExpiracion = new Date((EXPIRACION_EN_MINUTOS * 60 * 1000) + fechaEmision.getTime());

        return Jwts.builder()
                .header()
                .type("JWT")
                .and()
                .subject(user.getUsername())
                .issuedAt(fechaEmision)
                .expiration(fechaExpiracion)
                .claims(extraClaims)
                .signWith(generarLlave(), Jwts.SIG.HS256)
                .compact();
    }

    /**
     * Sobrecarga del método para generar token sin claims adicionales
     */
    public String generarToken(UserDetails user) {
        return generarToken(user, new HashMap<>());
    }

    /**
     * Función para generar la llave para la firma.
     * @return Llave generada.
     */
    private SecretKey generarLlave() {
        byte[] llaveSecreta = Decoders.BASE64.decode(LLAVE_SECRETA);
        return Keys.hmacShaKeyFor(llaveSecreta);
    }

    /**
     * Función que extrae el user de un token siempre que este sea válido.
     * @param jwt Token a verificar.
     * @return Username si existe
     */
    public String extraerUsuario(String jwt) {
        return extraerTodosClaims(jwt).getSubject();
    }

    /**
     * Función que extrae todos los claims de un token siempre que este sea válido.
     * @param jwt Token a verificar.
     * @return Todos los claims
     */
    private Claims extraerTodosClaims(String jwt) {
        return Jwts.parser()
                .verifyWith(generarLlave())
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }

    /**
     * Valida si el token es válido y no ha expirado
     * @param jwt Token a validar
     * @return true si es válido, false si no
     */
    public boolean validarToken(String jwt) {
        try {
            Jwts.parser()
                    .verifyWith(generarLlave())
                    .build()
                    .parseSignedClaims(jwt);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}