package com.topitop.topitopEcomercee.Service;

import java.util.List;
import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.DireccionUsuarioEntity;

public interface DireccionUsuarioService {
    
    Optional<DireccionUsuarioEntity> buscarPorId(Integer id);
    
    List<DireccionUsuarioEntity> listado();
    
    List<DireccionUsuarioEntity> listarPorUsuario(Integer idUsuario);
    
    DireccionUsuarioEntity guardar(DireccionUsuarioEntity entidad);
    
    DireccionUsuarioEntity actualizar(DireccionUsuarioEntity entidad);
    
    void eliminar(Integer id);
}
