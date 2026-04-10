package com.topitop.topitopEcomercee.Service;

import java.util.List;
import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;

public interface SubcategoriaService {
    
    Optional<SubcategoriaEntity> buscarPorId(Integer id);
    
    List<SubcategoriaEntity> listado();
    
    List<SubcategoriaEntity> listarPorCategoria(Integer idCategoria);
    
    List<SubcategoriaEntity> buscarPorNombre(String nombre);
    
    SubcategoriaEntity guardar(SubcategoriaEntity entidad);
    
    SubcategoriaEntity actualizar(SubcategoriaEntity entidad);
    
    void eliminar(Integer id);
}
