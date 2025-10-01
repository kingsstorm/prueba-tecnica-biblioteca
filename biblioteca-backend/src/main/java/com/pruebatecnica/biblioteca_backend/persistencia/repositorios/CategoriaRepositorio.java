package com.pruebatecnica.biblioteca_backend.persistencia.repositorios;

import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepositorio extends JpaRepository<Categoria, Long> {

    /**
     * Para listar las categorías no eliminadas
     * @return listado de categorías no eliminadas
     */
    List<Categoria> findByEliminadoFalseOrderByIdAsc();
}
