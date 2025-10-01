package com.pruebatecnica.biblioteca_backend.persistencia.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Usuario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "El libro debe contener un título.")
    private String username;

    @Column(nullable = false)
    @NotBlank(message = "El libro debe contener un título.")
    private String password;

    @Column(nullable = false)
    @NotBlank(message = "El libro debe contener un título.")
    private String nombre;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "usuario_roles", joinColumns = @JoinColumn(name = "usuario_id"))
    @Column(name = "rol")
    private Set<String> roles = new HashSet<>();

    @Column(nullable = false)
    private boolean activo;

    @Builder
    public Usuario(String username, String password, String nombre, Set<String> roles) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.roles = roles;
        this.activo = true;
    }
}