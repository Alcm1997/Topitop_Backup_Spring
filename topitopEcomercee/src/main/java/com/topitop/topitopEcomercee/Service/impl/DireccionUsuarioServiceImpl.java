package com.topitop.topitopEcomercee.Service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.topitop.topitopEcomercee.Entity.DireccionUsuarioEntity;
import com.topitop.topitopEcomercee.Repository.DireccionUsuarioRepository;
import com.topitop.topitopEcomercee.Service.DireccionUsuarioService;

@Service
public class DireccionUsuarioServiceImpl implements DireccionUsuarioService {
    
    private final DireccionUsuarioRepository direccionUsuarioRepository;

    public DireccionUsuarioServiceImpl(DireccionUsuarioRepository direccionUsuarioRepository) {
        this.direccionUsuarioRepository = direccionUsuarioRepository;
    }

    @Override
    public Optional<DireccionUsuarioEntity> buscarPorId(Integer id) {
        return direccionUsuarioRepository.findById(id);
    }

    @Override
    public List<DireccionUsuarioEntity> listado() {
        return direccionUsuarioRepository.findAll();
    }

    @Override
    public List<DireccionUsuarioEntity> listarPorUsuario(Integer idUsuario) {
        return direccionUsuarioRepository.findByUsuarioIdUsuario(idUsuario);
    }

    @Override
    public DireccionUsuarioEntity guardar(DireccionUsuarioEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("Los datos de la dirección son requeridos");
        }
        if (entidad.getDireccion() == null || entidad.getDireccion().trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección es obligatoria");
        }
        if (entidad.getCiudad() == null || entidad.getCiudad().trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad es obligatoria");
        }
        if (entidad.getDepartamento() == null || entidad.getDepartamento().trim().isEmpty()) {
            throw new IllegalArgumentException("El departamento es obligatorio");
        }
        if (entidad.getUsuario() == null) {
            throw new IllegalArgumentException("El usuario es obligatorio");
        }
        return direccionUsuarioRepository.save(entidad);
    }

    @Override
    public DireccionUsuarioEntity actualizar(DireccionUsuarioEntity entidad) {
        if (entidad == null || entidad.getIdDireccion() == null) {
            throw new IllegalArgumentException("Id de dirección requerido para actualizar");
        }
        if (!direccionUsuarioRepository.existsById(entidad.getIdDireccion())) {
            throw new IllegalArgumentException("Dirección no encontrada con id: " + entidad.getIdDireccion());
        }
        return direccionUsuarioRepository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        if (!direccionUsuarioRepository.existsById(id)) {
            throw new IllegalArgumentException("Dirección no encontrada con id: " + id);
        }
        direccionUsuarioRepository.deleteById(id);
    }
}
