package com.topitop.topitopEcomercee.Service;

import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;

public interface CarritoService {
    
    Optional<CarritoEntity> buscarPorId(Integer id);
    
    Optional<CarritoEntity> buscarPorUsuario(Integer idUsuario);
    
    CarritoEntity obtenerOCrearCarrito(Integer idUsuario);
    
    CarritoEntity guardar(CarritoEntity entidad);
    
    void vaciarCarrito(Integer idCarrito);
    
    void eliminar(Integer id);
}
