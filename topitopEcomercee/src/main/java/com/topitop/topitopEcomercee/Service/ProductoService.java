package com.topitop.topitopEcomercee.Service;

import java.util.List;
import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;

public interface ProductoService {
    
    Optional<ProductoEntity> buscarPorId(Integer id);
    
    List<ProductoEntity> listado();
    
    List<ProductoEntity> listarPorSubcategoria(Integer idSubcategoria);
    
    List<ProductoEntity> buscarPorNombre(String nombre);
    
    List<ProductoEntity> listarConStock();
    
    ProductoEntity guardar(ProductoEntity entidad);
    
    ProductoEntity actualizar(ProductoEntity entidad);
    
    void eliminar(Integer id);
}
