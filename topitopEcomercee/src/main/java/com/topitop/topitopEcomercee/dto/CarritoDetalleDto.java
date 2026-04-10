package com.topitop.topitopEcomercee.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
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
public class CarritoDetalleDto {

    private Integer idDetalle;

    @Positive(message = "El ID del carrito debe ser positivo")
    private Integer idCarrito;

    @NotNull(message = "El producto es obligatorio")
    @Positive(message = "El ID del producto debe ser positivo")
    private Integer idProducto;

    private String nombreProducto;

    private String imagenProducto;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    @Positive(message = "La cantidad debe ser un número positivo")
    private Integer cantidad;

    @DecimalMin(value = "0.01", message = "El precio unitario debe ser mayor a 0")
    @Positive(message = "El precio unitario debe ser positivo")
    private BigDecimal precioUnitario;

    @PositiveOrZero(message = "El subtotal no puede ser negativo")
    private BigDecimal subtotal;

    private String talla;
}
