package com.topitop.topitopEcomercee.Service.impl;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;
import com.topitop.topitopEcomercee.Repository.CarritoRepository;
import com.topitop.topitopEcomercee.Repository.CarritoDetalleRepository;
import com.topitop.topitopEcomercee.Repository.UsuarioRepository;
import com.topitop.topitopEcomercee.Service.CarritoService;

@Service
public class CarritoServiceImpl implements CarritoService {
    
    private final CarritoRepository carritoRepository;
    private final CarritoDetalleRepository carritoDetalleRepository;
    private final UsuarioRepository usuarioRepository;

    public CarritoServiceImpl(CarritoRepository carritoRepository, 
                              CarritoDetalleRepository carritoDetalleRepository,
                              UsuarioRepository usuarioRepository) {
        this.carritoRepository = carritoRepository;
        this.carritoDetalleRepository = carritoDetalleRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Optional<CarritoEntity> buscarPorId(Integer id) {
        return carritoRepository.findById(id);
    }

    @Override
    public Optional<CarritoEntity> buscarPorUsuario(Integer idUsuario) {
        return carritoRepository.findByUsuarioIdUsuario(idUsuario);
    }

    @Override
    public CarritoEntity obtenerOCrearCarrito(Integer idUsuario) {
        Optional<CarritoEntity> carritoExistente = carritoRepository.findByUsuarioIdUsuario(idUsuario);
        if (carritoExistente.isPresent()) {
            return carritoExistente.get();
        }
        
        UsuarioEntity usuario = usuarioRepository.findById(idUsuario)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con id: " + idUsuario));
        
        CarritoEntity nuevoCarrito = CarritoEntity.builder()
            .usuario(usuario)
            .fechaCreacion(LocalDateTime.now())
            .build();
        
        return carritoRepository.save(nuevoCarrito);
    }

    @Override
    public CarritoEntity guardar(CarritoEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("Los datos del carrito son requeridos");
        }
        if (entidad.getUsuario() == null) {
            throw new IllegalArgumentException("El usuario es obligatorio");
        }
        return carritoRepository.save(entidad);
    }

    @Override
    @Transactional
    public void vaciarCarrito(Integer idCarrito) {
        if (!carritoRepository.existsById(idCarrito)) {
            throw new IllegalArgumentException("Carrito no encontrado con id: " + idCarrito);
        }
        carritoDetalleRepository.deleteByCarritoIdCarrito(idCarrito);
    }

    @Override
    public void eliminar(Integer id) {
        if (!carritoRepository.existsById(id)) {
            throw new IllegalArgumentException("Carrito no encontrado con id: " + id);
        }
        carritoRepository.deleteById(id);
    }
}
