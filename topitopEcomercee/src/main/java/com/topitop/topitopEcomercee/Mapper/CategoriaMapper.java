package com.topitop.topitopEcomercee.Mapper;

import com.topitop.topitopEcomercee.dto.CategoriaDto;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;

public class CategoriaMapper {

    public static CategoriaEntity toEntity(CategoriaDto dto) {
        if (dto == null) {
            return null;
        }

        return CategoriaEntity.builder()
                .idCategoria(dto.getIdCategoria())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public static CategoriaDto toDto(CategoriaEntity entity) {
        if (entity == null) {
            return null;
        }

        return CategoriaDto.builder()
                .idCategoria(entity.getIdCategoria())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public static CategoriaEntity updateEntity(CategoriaDto dto, CategoriaEntity entity) {
        if (dto == null || entity == null) {
            return entity;
        }

        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());

        return entity;
    }
}
