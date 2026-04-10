package com.topitop.topitopEcomercee.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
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
public class ProductoDto {

    private Integer idProducto;

    @NotNull(message = "La subcategoría es obligatoria")
    @Positive(message = "El ID de subcategoría debe ser positivo")
    private Integer idSubcategoria;

    private String nombreSubcategoria;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 150, message = "El nombre debe tener entre 3 y 150 caracteres")
    @Pattern(message = "Ingrese un nombre válido para el producto", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,-]{3,150}$")
    private String nombre;

    @Size(max = 255, message = "La descripción no puede exceder 255 caracteres")
    @Pattern(message = "Ingrese una descripción válida", regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,;:!?¡¿()\"'-]{0,255}$")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Positive(message = "El precio debe ser un valor positivo")
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @PositiveOrZero(message = "El stock debe ser 0 o mayor")
    private Integer stock;

    @Size(max = 255, message = "La URL de imagen no puede exceder 255 caracteres")
    @Pattern(message = "Ingrese una URL válida", regexp = "^(https?://[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(/[^\\s]*)?)?$")
    private String imagenUrl;

    private Boolean activo;
}
