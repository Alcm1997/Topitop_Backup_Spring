package com.topitop.topitopEcomercee.Service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;
import com.topitop.topitopEcomercee.Repository.UsuarioRepository;
import com.topitop.topitopEcomercee.Service.UsuarioService;
import com.topitop.topitopEcomercee.Util.PasswordHasher;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordHasher passwordHasher;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordHasher passwordHasher) {
        this.usuarioRepository = usuarioRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    public Optional<UsuarioEntity> buscarPorId(Integer id) {
        Optional<UsuarioEntity> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent() && !usuario.get().getActivo()) {
            return Optional.empty();
        }
        return usuario;
    }

    @Override
    public Optional<UsuarioEntity> buscarPorEmail(String email) {
        return usuarioRepository.findByEmailAndActivo(email, true);
    }

    @Override
    public List<UsuarioEntity> listado() {
        return usuarioRepository.findByActivo(true);
    }

    @Override
    public UsuarioEntity guardar(UsuarioEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("Los datos del usuario son requeridos");
        }
        if (entidad.getNombre() == null || entidad.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario es obligatorio");
        }
        if (entidad.getApellido() == null || entidad.getApellido().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido del usuario es obligatorio");
        }
        if (entidad.getEmail() == null || entidad.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("El email del usuario es obligatorio");
        }
        if (entidad.getPasswordHash() == null || entidad.getPasswordHash().trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña del usuario es obligatoria");
        }
        
        // Hashear la contraseña si no está ya hasheada (detectar si es texto plano)
        String password = entidad.getPasswordHash();
        if (!isAlreadyHashed(password)) {
            entidad.setPasswordHash(passwordHasher.hashPassword(password));
        }
        
        if (usuarioRepository.existsByEmailAndActivo(entidad.getEmail(), true)) {
            throw new IllegalArgumentException("Ya existe un usuario con el email: " + entidad.getEmail());
        }
        
        if (entidad.getActivo() == null) {
            entidad.setActivo(true);
        }
        return usuarioRepository.save(entidad);
    }
    
    /**
     * Detecta si una contraseña está ya hasheada (formato BCrypt comienza con $2a$, $2b$, $2y$)
     */
    private boolean isAlreadyHashed(String password) {
        return password != null && password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$");
    }

    @Override
    public UsuarioEntity actualizar(UsuarioEntity entidad) {
        if (entidad == null || entidad.getIdUsuario() == null) {
            throw new IllegalArgumentException("Id de usuario requerido para actualizar");
        }
        Optional<UsuarioEntity> usuarioExistente = usuarioRepository.findById(entidad.getIdUsuario());
        if (usuarioExistente.isEmpty() || !usuarioExistente.get().getActivo()) {
            throw new IllegalArgumentException("Usuario no encontrado con id: " + entidad.getIdUsuario());
        }
        return usuarioRepository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<UsuarioEntity> usuario = usuarioRepository.findById(id);
        if (usuario.isEmpty() || !usuario.get().getActivo()) {
            throw new IllegalArgumentException("Usuario no encontrado con id: " + id);
        }
        UsuarioEntity usuarioADesactivar = usuario.get();
        usuarioADesactivar.setActivo(false);
        usuarioRepository.save(usuarioADesactivar);
    }

    @Override
    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmailAndActivo(email, true);
    }
}
