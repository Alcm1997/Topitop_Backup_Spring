package com.topitop.topitopEcomercee.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.DireccionUsuarioEntity;

public interface DireccionUsuarioRepository extends JpaRepository<DireccionUsuarioEntity, Integer> {
    
    List<DireccionUsuarioEntity> findByUsuarioIdUsuario(Integer idUsuario);
}
