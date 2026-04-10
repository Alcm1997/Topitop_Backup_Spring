package com.topitop.topitopEcomercee.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class CategoriaDto {

    private Integer idCategoria;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Pattern(message = "Ingrese un nombre válido para la categoría", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.&-]{3,100}$")
    private String nombre;

    @Size(max = 255, message = "La descripción no puede exceder 255 caracteres")
    @Pattern(message = "Ingrese una descripción válida", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,;:!?¡¿()\"'-]{0,255}$")
    private String descripcion;

    private Boolean activo;
}
