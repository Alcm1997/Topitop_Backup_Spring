package com.topitop.topitopEcomercee.Service;

import java.util.List;
import java.util.Optional;
import com.topitop.topitopEcomercee.Entity.CarritoDetalleEntity;

public interface CarritoDetalleService {
    
    Optional<CarritoDetalleEntity> buscarPorId(Integer id);
    
    List<CarritoDetalleEntity> listarPorCarrito(Integer idCarrito);
    
    CarritoDetalleEntity guardar(CarritoDetalleEntity entidad);
    
    CarritoDetalleEntity agregarProducto(Integer idCarrito, Integer idProducto, Integer cantidad, String talla);
    
    CarritoDetalleEntity actualizarCantidad(Integer idDetalle, Integer cantidad);
    
    void eliminar(Integer id);
    
    void eliminarPorCarrito(Integer idCarrito);
}
