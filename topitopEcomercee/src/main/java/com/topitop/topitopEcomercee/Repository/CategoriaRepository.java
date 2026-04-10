package com.topitop.topitopEcomercee.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Integer> {
    
    List<CategoriaEntity> findByNombreContainingIgnoreCase(String nombre);
    
    List<CategoriaEntity> findByActivo(Boolean activo);
    
    List<CategoriaEntity> findByNombreContainingIgnoreCaseAndActivo(String nombre, Boolean activo);
}
