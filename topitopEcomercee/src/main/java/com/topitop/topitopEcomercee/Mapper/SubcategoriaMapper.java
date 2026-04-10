package com.topitop.topitopEcomercee.Mapper;

import com.topitop.topitopEcomercee.dto.SubcategoriaDto;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;

public class SubcategoriaMapper {

    public static SubcategoriaEntity toEntity(SubcategoriaDto dto, CategoriaEntity categoria) {
        if (dto == null) {
            return null;
        }

        return SubcategoriaEntity.builder()
                .idSubcategoria(dto.getIdSubcategoria())
                .categoria(categoria)
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public static SubcategoriaDto toDto(SubcategoriaEntity entity) {
        if (entity == null) {
            return null;
        }

        return SubcategoriaDto.builder()
                .idSubcategoria(entity.getIdSubcategoria())
                .idCategoria(entity.getCategoria() != null ? entity.getCategoria().getIdCategoria() : null)
                .nombreCategoria(entity.getCategoria() != null ? entity.getCategoria().getNombre() : null)
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public static SubcategoriaEntity updateEntity(SubcategoriaDto dto, SubcategoriaEntity entity, CategoriaEntity categoria) {
        if (dto == null || entity == null) {
            return entity;
        }

        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        if (categoria != null) {
            entity.setCategoria(categoria);
        }

        return entity;
    }
}
