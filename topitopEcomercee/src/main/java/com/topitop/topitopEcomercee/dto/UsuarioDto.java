package com.topitop.topitopEcomercee.dto;

import jakarta.validation.constraints.Email;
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
public class UsuarioDto {

    private Integer idUsuario;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Pattern(message = "Ingrese un nombre válido (solo letras y espacios)", regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{2,100}$")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido debe tener entre 2 y 100 caracteres")
    @Pattern(message = "Ingrese un apellido válido (solo letras y espacios)", regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{2,100}$")
    private String apellido;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe tener un formato válido")
    @Size(max = 150, message = "El email no puede exceder 150 caracteres")
    @Pattern(message = "Ingrese un email válido", regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, max = 50, message = "La contraseña debe tener entre 6 y 50 caracteres")
    @Pattern(message = "La contraseña debe contener letras y números", regexp = "^(?=.*[a-zA-Z])(?=.*[0-9]).{6,50}$")
    private String password;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(message = "El teléfono debe comenzar con 9 y tener 9 dígitos", regexp = "^[9][0-9]{8}$")
    private String telefono;

    private Boolean activo;
}
