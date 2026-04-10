package com.topitop.topitopEcomercee.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Integer> {
    
    List<ProductoEntity> findBySubcategoriaIdSubcategoria(Integer idSubcategoria);
    
    List<ProductoEntity> findByNombreContainingIgnoreCase(String nombre);
    
    List<ProductoEntity> findByStockGreaterThan(Integer stock);
    
    List<ProductoEntity> findByActivo(Boolean activo);
    
    List<ProductoEntity> findBySubcategoriaIdSubcategoriaAndActivo(Integer idSubcategoria, Boolean activo);
    
    List<ProductoEntity> findByNombreContainingIgnoreCaseAndActivo(String nombre, Boolean activo);
    
    List<ProductoEntity> findByStockGreaterThanAndActivo(Integer stock, Boolean activo);
}
