package com.topitop.topitopEcomercee.Mapper;

import com.topitop.topitopEcomercee.dto.UsuarioDto;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;

public class UsuarioMapper {

    public static UsuarioEntity toEntity(UsuarioDto dto) {
        if (dto == null) {
            return null;
        }

        return UsuarioEntity.builder()
                .idUsuario(dto.getIdUsuario())
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .passwordHash(dto.getPassword())
                .telefono(dto.getTelefono())
                .build();
    }

    public static UsuarioDto toDto(UsuarioEntity entity) {
        if (entity == null) {
            return null;
        }

        return UsuarioDto.builder()
                .idUsuario(entity.getIdUsuario())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .email(entity.getEmail())
                .telefono(entity.getTelefono())
                .build();
    }

    public static UsuarioEntity updateEntity(UsuarioDto dto, UsuarioEntity entity) {
        if (dto == null || entity == null) {
            return entity;
        }

        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            entity.setPasswordHash(dto.getPassword());
        }

        return entity;
    }
}
