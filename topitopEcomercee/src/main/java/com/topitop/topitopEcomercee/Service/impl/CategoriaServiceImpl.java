package com.topitop.topitopEcomercee.Service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;
import com.topitop.topitopEcomercee.Repository.CategoriaRepository;
import com.topitop.topitopEcomercee.Service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    
    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Optional<CategoriaEntity> buscarPorId(Integer id) {
        Optional<CategoriaEntity> categoria = categoriaRepository.findById(id);
        // Verificar que la categoría esté activa
        if (categoria.isPresent() && !categoria.get().getActivo()) {
            return Optional.empty();
        }
        return categoria;
    }

    @Override
    public List<CategoriaEntity> listado() {
        // Solo retornar categorías activas
        return categoriaRepository.findByActivo(true);
    }

    @Override
    public List<CategoriaEntity> buscarPorNombre(String nombre) {
        // Solo retornar categorías activas que coincidan con el nombre
        return categoriaRepository.findByNombreContainingIgnoreCaseAndActivo(nombre, true);
    }

    @Override
    public CategoriaEntity guardar(CategoriaEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("Los datos de la categoría son requeridos");
        }
        if (entidad.getNombre() == null || entidad.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio");
        }
        // Establecer activo en true por defecto si no se especifica
        if (entidad.getActivo() == null) {
            entidad.setActivo(true);
        }
        return categoriaRepository.save(entidad);
    }

    @Override
    public CategoriaEntity actualizar(CategoriaEntity entidad) {
        if (entidad == null || entidad.getIdCategoria() == null) {
            throw new IllegalArgumentException("Id de categoría requerido para actualizar");
        }
        Optional<CategoriaEntity> categoriaExistente = categoriaRepository.findById(entidad.getIdCategoria());
        if (categoriaExistente.isEmpty() || !categoriaExistente.get().getActivo()) {
            throw new IllegalArgumentException("Categoría no encontrada con id: " + entidad.getIdCategoria());
        }
        return categoriaRepository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<CategoriaEntity> categoria = categoriaRepository.findById(id);
        if (categoria.isEmpty() || !categoria.get().getActivo()) {
            throw new IllegalArgumentException("Categoría no encontrada con id: " + id);
        }
        // Desactivar en lugar de eliminar
        CategoriaEntity categoriaADesactivar = categoria.get();
        categoriaADesactivar.setActivo(false);
        categoriaRepository.save(categoriaADesactivar);
    }
}
