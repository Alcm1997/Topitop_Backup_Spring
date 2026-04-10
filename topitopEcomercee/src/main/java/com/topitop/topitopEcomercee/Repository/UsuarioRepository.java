package com.topitop.topitopEcomercee.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
    
    Optional<UsuarioEntity> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<UsuarioEntity> findByActivo(Boolean activo);
    
    Optional<UsuarioEntity> findByEmailAndActivo(String email, Boolean activo);
    
    boolean existsByEmailAndActivo(String email, Boolean activo);
}
