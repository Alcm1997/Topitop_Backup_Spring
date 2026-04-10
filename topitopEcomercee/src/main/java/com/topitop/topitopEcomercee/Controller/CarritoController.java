package com.topitop.topitopEcomercee.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.topitop.topitopEcomercee.dto.CarritoDto;
import com.topitop.topitopEcomercee.dto.CarritoDetalleDto;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;
import com.topitop.topitopEcomercee.Entity.CarritoDetalleEntity;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Mapper.CarritoMapper;
import com.topitop.topitopEcomercee.Mapper.CarritoDetalleMapper;
import com.topitop.topitopEcomercee.Service.CarritoService;
import com.topitop.topitopEcomercee.Service.CarritoDetalleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {
    
    private final CarritoService carritoService;
    private final CarritoDetalleService carritoDetalleService;

    public CarritoController(CarritoService carritoService, CarritoDetalleService carritoDetalleService) {
        this.carritoService = carritoService;
        this.carritoDetalleService = carritoDetalleService;
    }

    @PostMapping
    public ResponseEntity<CarritoDto> crear(@Valid @RequestBody CarritoDto dto) {
        CarritoEntity entity = CarritoMapper.toEntity(dto);
        CarritoEntity guardado = carritoService.guardar(entity);
        return ResponseEntity.status(201).body(CarritoMapper.toDto(guardado));
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<CarritoDto> obtenerCarritoUsuario(@PathVariable Integer idUsuario) {
        CarritoEntity carrito = carritoService.obtenerOCrearCarrito(idUsuario);
        return ResponseEntity.ok(CarritoMapper.toDto(carrito));
    }

    @GetMapping("/{idCarrito}")
    public ResponseEntity<CarritoDto> obtenerCarrito(@PathVariable Integer idCarrito) {
        CarritoEntity carrito = carritoService.buscarPorId(idCarrito)
                .orElseThrow(() -> new RecursoNoEncontradoException("Carrito", idCarrito));
        return ResponseEntity.ok(CarritoMapper.toDto(carrito));
    }

    @GetMapping("/{idCarrito}/items")
    public ResponseEntity<List<CarritoDetalleDto>> listarItems(@PathVariable Integer idCarrito) {
        List<CarritoDetalleDto> items = carritoDetalleService.listarPorCarrito(idCarrito).stream()
                .map(CarritoDetalleMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(items);
    }

    @PostMapping("/{idCarrito}/agregar")
    public ResponseEntity<CarritoDetalleDto> agregarProducto(
            @PathVariable Integer idCarrito, 
            @Valid @RequestBody CarritoDetalleDto dto) {
        CarritoDetalleEntity detalle = carritoDetalleService.agregarProducto(
                idCarrito, dto.getIdProducto(), dto.getCantidad(), dto.getTalla());
        return ResponseEntity.status(201).body(CarritoDetalleMapper.toDto(detalle));
    }

    @PostMapping("/item")
    public ResponseEntity<CarritoDetalleDto> crearDetalle(@Valid @RequestBody CarritoDetalleDto dto) {
        CarritoDetalleEntity entity = CarritoDetalleMapper.toEntity(dto);
        CarritoDetalleEntity guardado = carritoDetalleService.guardar(entity);
        return ResponseEntity.status(201).body(CarritoDetalleMapper.toDto(guardado));
    }

    @PutMapping("/item/{idDetalle}")
    public ResponseEntity<CarritoDetalleDto> actualizarCantidad(
            @PathVariable Integer idDetalle, 
            @RequestBody CarritoDetalleDto dto) {
        CarritoDetalleEntity detalle = carritoDetalleService.actualizarCantidad(idDetalle, dto.getCantidad());
        return ResponseEntity.ok(CarritoDetalleMapper.toDto(detalle));
    }

    @DeleteMapping("/item/{idDetalle}")
    public ResponseEntity<Void> eliminarItem(@PathVariable Integer idDetalle) {
        carritoDetalleService.eliminar(idDetalle);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{idCarrito}/vaciar")
    public ResponseEntity<Void> vaciarCarrito(@PathVariable Integer idCarrito) {
        carritoService.vaciarCarrito(idCarrito);
        return ResponseEntity.noContent().build();
    }
}
