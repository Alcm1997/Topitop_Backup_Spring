package com.topitop.topitopEcomercee.Service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;
import com.topitop.topitopEcomercee.Repository.SubcategoriaRepository;
import com.topitop.topitopEcomercee.Service.SubcategoriaService;

@Service
public class SubcategoriaServiceImpl implements SubcategoriaService {
    
    private final SubcategoriaRepository subcategoriaRepository;

    public SubcategoriaServiceImpl(SubcategoriaRepository subcategoriaRepository) {
        this.subcategoriaRepository = subcategoriaRepository;
    }

    @Override
    public Optional<SubcategoriaEntity> buscarPorId(Integer id) {
        Optional<SubcategoriaEntity> subcategoria = subcategoriaRepository.findById(id);
        if (subcategoria.isPresent() && !subcategoria.get().getActivo()) {
            return Optional.empty();
        }
        return subcategoria;
    }

    @Override
    public List<SubcategoriaEntity> listado() {
        return subcategoriaRepository.findByActivo(true);
    }

    @Override
    public List<SubcategoriaEntity> listarPorCategoria(Integer idCategoria) {
        return subcategoriaRepository.findByCategoriaIdCategoriaAndActivo(idCategoria, true);
    }

    @Override
    public List<SubcategoriaEntity> buscarPorNombre(String nombre) {
        return subcategoriaRepository.findByNombreContainingIgnoreCaseAndActivo(nombre, true);
    }

    @Override
    public SubcategoriaEntity guardar(SubcategoriaEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("Los datos de la subcategoría son requeridos");
        }
        if (entidad.getNombre() == null || entidad.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la subcategoría es obligatorio");
        }
        if (entidad.getCategoria() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        if (entidad.getActivo() == null) {
            entidad.setActivo(true);
        }
        return subcategoriaRepository.save(entidad);
    }

    @Override
    public SubcategoriaEntity actualizar(SubcategoriaEntity entidad) {
        if (entidad == null || entidad.getIdSubcategoria() == null) {
            throw new IllegalArgumentException("Id de subcategoría requerido para actualizar");
        }
        Optional<SubcategoriaEntity> subcategoriaExistente = subcategoriaRepository.findById(entidad.getIdSubcategoria());
        if (subcategoriaExistente.isEmpty() || !subcategoriaExistente.get().getActivo()) {
            throw new IllegalArgumentException("Subcategoría no encontrada con id: " + entidad.getIdSubcategoria());
        }
        return subcategoriaRepository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<SubcategoriaEntity> subcategoria = subcategoriaRepository.findById(id);
        if (subcategoria.isEmpty() || !subcategoria.get().getActivo()) {
            throw new IllegalArgumentException("Subcategoría no encontrada con id: " + id);
        }
        SubcategoriaEntity subcategoriaADesactivar = subcategoria.get();
        subcategoriaADesactivar.setActivo(false);
        subcategoriaRepository.save(subcategoriaADesactivar);
    }
}
