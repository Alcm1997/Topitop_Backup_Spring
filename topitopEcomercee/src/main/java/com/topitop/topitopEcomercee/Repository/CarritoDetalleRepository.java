package com.topitop.topitopEcomercee.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.topitop.topitopEcomercee.Entity.CarritoDetalleEntity;

public interface CarritoDetalleRepository extends JpaRepository<CarritoDetalleEntity, Integer> {
    
    List<CarritoDetalleEntity> findByCarritoIdCarrito(Integer idCarrito);
    
    Optional<CarritoDetalleEntity> findByCarritoIdCarritoAndProductoIdProducto(Integer idCarrito, Integer idProducto);
    
    void deleteByCarritoIdCarrito(Integer idCarrito);
}
