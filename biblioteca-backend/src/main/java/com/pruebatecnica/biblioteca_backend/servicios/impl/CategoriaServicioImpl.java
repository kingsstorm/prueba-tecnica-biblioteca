package com.pruebatecnica.biblioteca_backend.servicios.impl;

import com.pruebatecnica.biblioteca_backend.dto.CategoriaDTO;
import com.pruebatecnica.biblioteca_backend.excepciones.RecursoNoEncontradoExcepcion;
import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Categoria;
import com.pruebatecnica.biblioteca_backend.persistencia.repositorios.CategoriaRepositorio;
import com.pruebatecnica.biblioteca_backend.servicios.CategoriaServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoriaServicioImpl implements CategoriaServicio {

    private final CategoriaRepositorio categoriaRepositorio;


    @Override
    public List<CategoriaDTO> listar() {
        return categoriaRepositorio.findByEliminadoFalseOrderByIdAsc()
                .stream().map(CategoriaDTO::new).toList();
    }

    @Override
    public CategoriaDTO buscarPorId(long id) {
        Categoria categoriaExistente = obtenerCategoriaPorId(id);

        return new CategoriaDTO(categoriaExistente);
    }

    @Override
    public CategoriaDTO guardar(CategoriaDTO categoria) {
        Categoria categoriaNueva = Categoria.builder()
                .nombre(categoria.getNombre())
                .build();

        Categoria guardado =  categoriaRepositorio.save(categoriaNueva);
        return new CategoriaDTO(guardado);
    }

    @Override
    public CategoriaDTO actualizar(long id, CategoriaDTO categoriaActualizada) {
        Categoria categoriaExistente = obtenerCategoriaPorId(id);

        categoriaExistente.setNombre(categoriaActualizada.getNombre());

        Categoria guardado =  categoriaRepositorio.save(categoriaExistente);
        return new CategoriaDTO(guardado);
    }

    @Override
    public CategoriaDTO eliminar(long id) {
        Categoria categoriaExistente = obtenerCategoriaPorId(id);

        categoriaExistente.setEliminado(true);

        Categoria guardado = categoriaRepositorio.save(categoriaExistente);

        return new CategoriaDTO(guardado);
    }

    /**
     * Hago este metodo de utileria para no repetir la busqueda de una categoria por id
     * pero lo dejo publico para emplearlo en libro tambien, por escalabilidad
     */
    public Categoria obtenerCategoriaPorId(long id) {
        return categoriaRepositorio.findById(id)
                .filter(categoria -> !categoria.isEliminado())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Categoría no encontrada."));
    }
}
