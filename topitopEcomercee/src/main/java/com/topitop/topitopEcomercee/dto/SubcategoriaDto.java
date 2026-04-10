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
public class SubcategoriaDto {

    private Integer idSubcategoria;

    @NotNull(message = "La categoría es obligatoria")
    @Positive(message = "El ID de categoría debe ser positivo")
    private Integer idCategoria;

    private String nombreCategoria;

    @NotBlank(message = "El nombre de la subcategoría es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Pattern(message = "Ingrese un nombre válido para la subcategoría", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.&-]{3,100}$")
    private String nombre;

    @Size(max = 255, message = "La descripción no puede exceder 255 caracteres")
    @Pattern(message = "Ingrese una descripción válida", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,;:!?¡¿()\"'-]{0,255}$")
    private String descripcion;

    private Boolean activo;
}
