package com.topitop.topitopEcomercee.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;

public interface CarritoRepository extends JpaRepository<CarritoEntity, Integer> {
    
    Optional<CarritoEntity> findByUsuarioIdUsuario(Integer idUsuario);
}
