package com.topitop.topitopEcomercee.Service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.topitop.topitopEcomercee.Entity.CarritoDetalleEntity;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;
import com.topitop.topitopEcomercee.Repository.CarritoDetalleRepository;
import com.topitop.topitopEcomercee.Repository.CarritoRepository;
import com.topitop.topitopEcomercee.Repository.ProductoRepository;
import com.topitop.topitopEcomercee.Service.CarritoDetalleService;

@Service
public class CarritoDetalleServiceImpl implements CarritoDetalleService {
    
    private final CarritoDetalleRepository carritoDetalleRepository;
    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public CarritoDetalleServiceImpl(CarritoDetalleRepository carritoDetalleRepository,
                                     CarritoRepository carritoRepository,
                                     ProductoRepository productoRepository) {
        this.carritoDetalleRepository = carritoDetalleRepository;
        this.carritoRepository = carritoRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public Optional<CarritoDetalleEntity> buscarPorId(Integer id) {
        return carritoDetalleRepository.findById(id);
    }

    @Override
    public List<CarritoDetalleEntity> listarPorCarrito(Integer idCarrito) {
        return carritoDetalleRepository.findByCarritoIdCarrito(idCarrito);
    }

    @Override
    public CarritoDetalleEntity guardar(CarritoDetalleEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("El detalle del carrito es requerido");
        }
        if (entidad.getCarrito() == null || entidad.getCarrito().getIdCarrito() == null) {
            throw new IllegalArgumentException("El carrito es obligatorio");
        }
        if (entidad.getProducto() == null || entidad.getProducto().getIdProducto() == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (entidad.getCantidad() == null || entidad.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        
        return carritoDetalleRepository.save(entidad);
    }

    @Override
    public CarritoDetalleEntity agregarProducto(Integer idCarrito, Integer idProducto, Integer cantidad, String talla) {
        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        
        CarritoEntity carrito = carritoRepository.findById(idCarrito)
            .orElseThrow(() -> new IllegalArgumentException("Carrito no encontrado con id: " + idCarrito));
        
        ProductoEntity producto = productoRepository.findById(idProducto)
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con id: " + idProducto));
        
        if (producto.getStock() < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente. Disponible: " + producto.getStock());
        }
        
        Optional<CarritoDetalleEntity> detalleExistente = carritoDetalleRepository
            .findByCarritoIdCarritoAndProductoIdProducto(idCarrito, idProducto);
        
        if (detalleExistente.isPresent()) {
            CarritoDetalleEntity detalle = detalleExistente.get();
            detalle.setCantidad(detalle.getCantidad() + cantidad);
            if (talla != null) {
                detalle.setTalla(talla);
            }
            return carritoDetalleRepository.save(detalle);
        }
        
        CarritoDetalleEntity nuevoDetalle = CarritoDetalleEntity.builder()
            .carrito(carrito)
            .producto(producto)
            .cantidad(cantidad)
            .precioUnitario(producto.getPrecio())
            .talla(talla)
            .build();
        
        return carritoDetalleRepository.save(nuevoDetalle);
    }

    @Override
    public CarritoDetalleEntity actualizarCantidad(Integer idDetalle, Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        
        CarritoDetalleEntity detalle = carritoDetalleRepository.findById(idDetalle)
            .orElseThrow(() -> new IllegalArgumentException("Detalle no encontrado con id: " + idDetalle));
        
        if (detalle.getProducto().getStock() < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente. Disponible: " + detalle.getProducto().getStock());
        }
        
        detalle.setCantidad(cantidad);
        return carritoDetalleRepository.save(detalle);
    }

    @Override
    public void eliminar(Integer id) {
        if (!carritoDetalleRepository.existsById(id)) {
            throw new IllegalArgumentException("Detalle no encontrado con id: " + id);
        }
        carritoDetalleRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void eliminarPorCarrito(Integer idCarrito) {
        carritoDetalleRepository.deleteByCarritoIdCarrito(idCarrito);
    }
}
