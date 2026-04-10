package com.topitop.topitopEcomercee.Service;

import java.util.List;
import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;

public interface CategoriaService {
    
    Optional<CategoriaEntity> buscarPorId(Integer id);
    
    List<CategoriaEntity> listado();
    
    List<CategoriaEntity> buscarPorNombre(String nombre);
    
    CategoriaEntity guardar(CategoriaEntity entidad);
    
    CategoriaEntity actualizar(CategoriaEntity entidad);
    
    void eliminar(Integer id);
}
