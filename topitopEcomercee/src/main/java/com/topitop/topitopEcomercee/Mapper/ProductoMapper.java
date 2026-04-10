package com.topitop.topitopEcomercee.Mapper;

import com.topitop.topitopEcomercee.dto.ProductoDto;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;

public class ProductoMapper {

    public static ProductoEntity toEntity(ProductoDto dto, SubcategoriaEntity subcategoria) {
        if (dto == null) {
            return null;
        }

        return ProductoEntity.builder()
                .idProducto(dto.getIdProducto())
                .subcategoria(subcategoria)
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .imagenUrl(dto.getImagenUrl())
                .build();
    }

    public static ProductoDto toDto(ProductoEntity entity) {
        if (entity == null) {
            return null;
        }

        return ProductoDto.builder()
                .idProducto(entity.getIdProducto())
                .idSubcategoria(entity.getSubcategoria() != null ? entity.getSubcategoria().getIdSubcategoria() : null)
                .nombreSubcategoria(entity.getSubcategoria() != null ? entity.getSubcategoria().getNombre() : null)
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .precio(entity.getPrecio())
                .stock(entity.getStock())
                .imagenUrl(entity.getImagenUrl())
                .build();
    }

    public static ProductoEntity updateEntity(ProductoDto dto, ProductoEntity entity, SubcategoriaEntity subcategoria) {
        if (dto == null || entity == null) {
            return entity;
        }

        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        entity.setPrecio(dto.getPrecio());
        entity.setStock(dto.getStock());
        entity.setImagenUrl(dto.getImagenUrl());
        if (subcategoria != null) {
            entity.setSubcategoria(subcategoria);
        }

        return entity;
    }
}
