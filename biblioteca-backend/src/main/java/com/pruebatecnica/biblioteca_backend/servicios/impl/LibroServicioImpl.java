package com.pruebatecnica.biblioteca_backend.servicios.impl;

import com.pruebatecnica.biblioteca_backend.dto.LibroDTO;
import com.pruebatecnica.biblioteca_backend.excepciones.RecursoNoEncontradoExcepcion;
import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Categoria;
import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Libro;
import com.pruebatecnica.biblioteca_backend.persistencia.repositorios.LibroRepositorio;
import com.pruebatecnica.biblioteca_backend.servicios.CategoriaServicio;
import com.pruebatecnica.biblioteca_backend.servicios.LibroServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class LibroServicioImpl implements LibroServicio {

    private final LibroRepositorio libroRepositorio;
    private final CategoriaServicio categoriaServicio;

    @Override
    public List<LibroDTO> listar() {
        return libroRepositorio.findByEliminadoFalseOrderByIdAsc()
                .stream().map(LibroDTO::new).toList();
    }

    @Override
    public LibroDTO buscarPorId(long id) {
        Libro libroExistente = libroRepositorio.findById(id)
                .filter(libro1 -> !libro1.isEliminado())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Libro no encontrado."));

        return new LibroDTO(libroExistente);
    }

    @Override
    public LibroDTO guardar(LibroDTO libro) {
        Categoria categoriaExistente = categoriaServicio.obtenerCategoriaPorId(libro.getCategoria().getId());

        Libro libroNuevo = Libro.builder()
                .titulo(libro.getTitulo())
                .isbn(libro.getIsbn())
                .autor(libro.getAutor())
                .editorial(libro.getEditorial())
                .fechaPublicacion(libro.getFechaPublicacion())
                .categoria(categoriaExistente)
                .build();

        Libro guardado =  libroRepositorio.save(libroNuevo);
        return new LibroDTO(guardado);
    }

    @Override
    public LibroDTO actualizar(long id, LibroDTO libroActualizado) {
        Libro libroExistente = libroRepositorio.findById(id)
                .filter(libro1 -> !libro1.isEliminado())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Libro no encontrado."));

        Categoria categoriaExistente = categoriaServicio.obtenerCategoriaPorId(libroActualizado.getCategoria().getId());

        libroExistente.setTitulo(libroActualizado.getTitulo());
        libroExistente.setIsbn(libroActualizado.getIsbn());
        libroExistente.setAutor(libroActualizado.getAutor());
        libroExistente.setEditorial(libroActualizado.getEditorial());
        libroExistente.setFechaPublicacion(libroActualizado.getFechaPublicacion());
        libroExistente.setCategoria(categoriaExistente);

        Libro guardado =   libroRepositorio.save(libroExistente);
        return new LibroDTO(guardado);
    }

    @Override
    public LibroDTO eliminar(long id) {
        Libro libroExistente = libroRepositorio.findById(id)
                .filter(libro1 -> !libro1.isEliminado())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Libro no encontrado."));

        libroExistente.setEliminado(true);

        Libro guardado = libroRepositorio.save(libroExistente);
        return new LibroDTO(guardado);
    }
}
