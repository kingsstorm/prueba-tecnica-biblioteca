package com.pruebatecnica.biblioteca_backend.persistencia.repositorios;

import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepositorio extends JpaRepository<Libro, Long> {

    /**
     * Para listar los libros no eliminados
     * @return listado de libros no eliminados
     */
    List<Libro> findByEliminadoFalseOrderByIdAsc();
}
