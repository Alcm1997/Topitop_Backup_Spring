package com.topitop.topitopEcomercee.Service;

import java.util.List;
import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;

public interface UsuarioService {
    
    Optional<UsuarioEntity> buscarPorId(Integer id);
    
    Optional<UsuarioEntity> buscarPorEmail(String email);
    
    List<UsuarioEntity> listado();
    
    UsuarioEntity guardar(UsuarioEntity entidad);
    
    UsuarioEntity actualizar(UsuarioEntity entidad);
    
    void eliminar(Integer id);
    
    boolean existeEmail(String email);
}
