package com.topitop.topitopEcomercee.dto;

import java.math.BigDecimal;
import java.util.List;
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
public class CarritoDto {

    private Integer idCarrito;

    @NotNull(message = "El ID de usuario es obligatorio")
    @Positive(message = "El ID de usuario debe ser positivo")
    private Integer idUsuario;

    private String nombreUsuario;

    private List<CarritoDetalleDto> detalles;

    @PositiveOrZero(message = "El total no puede ser negativo")
    private BigDecimal total;

    @PositiveOrZero(message = "La cantidad de items no puede ser negativa")
    private Integer cantidadItems;
}
