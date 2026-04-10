package com.topitop.topitopEcomercee.Mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import com.topitop.topitopEcomercee.dto.CarritoDto;
import com.topitop.topitopEcomercee.dto.CarritoDetalleDto;
import com.topitop.topitopEcomercee.Entity.CarritoEntity;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;

public class CarritoMapper {

    public static CarritoEntity toEntity(CarritoDto dto) {
        if (dto == null) {
            return null;
        }

        UsuarioEntity usuario = null;
        if (dto.getIdUsuario() != null) {
            usuario = new UsuarioEntity();
            usuario.setIdUsuario(dto.getIdUsuario());
        }

        return CarritoEntity.builder()
                .idCarrito(dto.getIdCarrito())
                .usuario(usuario)
                .build();
    }

    public static CarritoDto toDto(CarritoEntity entity) {
        if (entity == null) {
            return null;
        }

        List<CarritoDetalleDto> detalles = entity.getDetalles() != null ?
                entity.getDetalles().stream()
                        .map(CarritoDetalleMapper::toDto)
                        .collect(Collectors.toList()) : null;

        BigDecimal total = BigDecimal.ZERO;
        int cantidadItems = 0;

        if (detalles != null) {
            for (CarritoDetalleDto detalle : detalles) {
                if (detalle.getSubtotal() != null) {
                    total = total.add(detalle.getSubtotal());
                }
                if (detalle.getCantidad() != null) {
                    cantidadItems += detalle.getCantidad();
                }
            }
        }

        return CarritoDto.builder()
                .idCarrito(entity.getIdCarrito())
                .idUsuario(entity.getUsuario() != null ? entity.getUsuario().getIdUsuario() : null)
                .nombreUsuario(entity.getUsuario() != null ? 
                    entity.getUsuario().getNombre() + " " + entity.getUsuario().getApellido() : null)
                .detalles(detalles)
                .total(total)
                .cantidadItems(cantidadItems)
                .build();
    }

    public static CarritoEntity updateEntity(CarritoDto dto, CarritoEntity entity) {
        if (dto == null || entity == null) {
            return entity;
        }

        if (dto.getIdUsuario() != null) {
            UsuarioEntity usuario = new UsuarioEntity();
            usuario.setIdUsuario(dto.getIdUsuario());
            entity.setUsuario(usuario);
        }

        return entity;
    }
}
