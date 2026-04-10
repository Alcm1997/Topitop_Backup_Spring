package com.topitop.topitopEcomercee.Mapper;

import java.math.BigDecimal;
import com.topitop.topitopEcomercee.dto.CarritoDetalleDto;
import com.topitop.topitopEcomercee.Entity.CarritoDetalleEntity;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;

public class CarritoDetalleMapper {

    public static CarritoDetalleEntity toEntity(CarritoDetalleDto dto) {
        if (dto == null) {
            return null;
        }

        CarritoEntity carrito = null;
        if (dto.getIdCarrito() != null) {
            carrito = new CarritoEntity();
            carrito.setIdCarrito(dto.getIdCarrito());
        }

        ProductoEntity producto = null;
        if (dto.getIdProducto() != null) {
            producto = new ProductoEntity();
            producto.setIdProducto(dto.getIdProducto());
        }

        return CarritoDetalleEntity.builder()
                .idDetalle(dto.getIdDetalle())
                .carrito(carrito)
                .producto(producto)
                .cantidad(dto.getCantidad())
                .precioUnitario(dto.getPrecioUnitario())
                .talla(dto.getTalla())
                .build();
    }

    public static CarritoDetalleDto toDto(CarritoDetalleEntity entity) {
        if (entity == null) {
            return null;
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        if (entity.getPrecioUnitario() != null && entity.getCantidad() != null) {
            subtotal = entity.getPrecioUnitario().multiply(BigDecimal.valueOf(entity.getCantidad()));
        }

        return CarritoDetalleDto.builder()
                .idDetalle(entity.getIdDetalle())
                .idCarrito(entity.getCarrito() != null ? entity.getCarrito().getIdCarrito() : null)
                .idProducto(entity.getProducto() != null ? entity.getProducto().getIdProducto() : null)
                .nombreProducto(entity.getProducto() != null ? entity.getProducto().getNombre() : null)
                .imagenProducto(entity.getProducto() != null ? entity.getProducto().getImagenUrl() : null)
                .cantidad(entity.getCantidad())
                .precioUnitario(entity.getPrecioUnitario())
                .subtotal(subtotal)
                .talla(entity.getTalla())
                .build();
    }

    public static CarritoDetalleEntity updateEntity(CarritoDetalleDto dto, CarritoDetalleEntity entity) {
        if (dto == null || entity == null) {
            return entity;
        }

        if (dto.getCantidad() != null) {
            entity.setCantidad(dto.getCantidad());
        }
        if (dto.getPrecioUnitario() != null) {
            entity.setPrecioUnitario(dto.getPrecioUnitario());
        }
        if (dto.getTalla() != null) {
            entity.setTalla(dto.getTalla());
        }

        return entity;
    }
}
