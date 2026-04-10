package com.topitop.topitopEcomercee.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DireccionUsuarioDto {

    private Integer idDireccion;

    @NotNull(message = "El usuario es obligatorio")
    @Positive(message = "El ID de usuario debe ser positivo")
    private Integer idUsuario;

    private String nombreUsuario;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(min = 5, max = 255, message = "La dirección debe tener entre 5 y 255 caracteres")
    @Pattern(message = "Ingrese una dirección válida", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,#°-]{5,255}$")
    private String direccion;

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(min = 2, max = 100, message = "La ciudad debe tener entre 2 y 100 caracteres")
    @Pattern(message = "Ingrese una ciudad válida", regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s.-]{2,100}$")
    private String ciudad;

    @NotBlank(message = "El departamento es obligatorio")
    @Size(min = 2, max = 100, message = "El departamento debe tener entre 2 y 100 caracteres")
    @Pattern(message = "Ingrese un departamento válido", regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s.-]{2,100}$")
    private String departamento;

    @Size(max = 255, message = "La referencia no puede exceder 255 caracteres")
    @Pattern(message = "Ingrese una referencia válida", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,;:()-]{0,255}$")
    private String referencia;

    @Size(min = 4, max = 20, message = "El código postal debe tener entre 4 y 20 caracteres")
    @Pattern(message = "Ingrese un código postal válido (solo números y letras)", regexp = "^[a-zA-Z0-9-]{4,20}$")
    private String codigoPostal;
}
