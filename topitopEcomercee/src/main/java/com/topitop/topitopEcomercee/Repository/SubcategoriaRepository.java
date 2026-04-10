package com.topitop.topitopEcomercee.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;

public interface SubcategoriaRepository extends JpaRepository<SubcategoriaEntity, Integer> {
    
    List<SubcategoriaEntity> findByCategoriaIdCategoria(Integer idCategoria);
    
    List<SubcategoriaEntity> findByNombreContainingIgnoreCase(String nombre);
    
    List<SubcategoriaEntity> findByActivo(Boolean activo);
    
    List<SubcategoriaEntity> findByCategoriaIdCategoriaAndActivo(Integer idCategoria, Boolean activo);
    
    List<SubcategoriaEntity> findByNombreContainingIgnoreCaseAndActivo(String nombre, Boolean activo);
}
