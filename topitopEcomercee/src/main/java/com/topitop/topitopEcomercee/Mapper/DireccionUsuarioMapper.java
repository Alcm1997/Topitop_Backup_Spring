package com.topitop.topitopEcomercee.Mapper;

import com.topitop.topitopEcomercee.dto.DireccionUsuarioDto;
import com.topitop.topitopEcomercee.Entity.DireccionUsuarioEntity;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;

public class DireccionUsuarioMapper {

    public static DireccionUsuarioEntity toEntity(DireccionUsuarioDto dto, UsuarioEntity usuario) {
        if (dto == null) {
            return null;
        }

        return DireccionUsuarioEntity.builder()
                .idDireccion(dto.getIdDireccion())
                .usuario(usuario)
                .direccion(dto.getDireccion())
                .ciudad(dto.getCiudad())
                .departamento(dto.getDepartamento())
                .referencia(dto.getReferencia())
                .codigoPostal(dto.getCodigoPostal())
                .build();
    }

    public static DireccionUsuarioDto toDto(DireccionUsuarioEntity entity) {
        if (entity == null) {
            return null;
        }

        return DireccionUsuarioDto.builder()
                .idDireccion(entity.getIdDireccion())
                .idUsuario(entity.getUsuario() != null ? entity.getUsuario().getIdUsuario() : null)
                .nombreUsuario(entity.getUsuario() != null ? 
                    entity.getUsuario().getNombre() + " " + entity.getUsuario().getApellido() : null)
                .direccion(entity.getDireccion())
                .ciudad(entity.getCiudad())
                .departamento(entity.getDepartamento())
                .referencia(entity.getReferencia())
                .codigoPostal(entity.getCodigoPostal())
                .build();
    }

    public static DireccionUsuarioEntity updateEntity(DireccionUsuarioDto dto, DireccionUsuarioEntity entity) {
        if (dto == null || entity == null) {
            return entity;
        }

        entity.setDireccion(dto.getDireccion());
        entity.setCiudad(dto.getCiudad());
        entity.setDepartamento(dto.getDepartamento());
        entity.setReferencia(dto.getReferencia());
        entity.setCodigoPostal(dto.getCodigoPostal());

        return entity;
    }
}
