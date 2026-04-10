package com.topitop.topitopEcomercee.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.topitop.topitopEcomercee.dto.UsuarioDto;
import com.topitop.topitopEcomercee.dto.LoginDto;
import com.topitop.topitopEcomercee.dto.AuthResponseDto;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;
import com.topitop.topitopEcomercee.Mapper.UsuarioMapper;
import com.topitop.topitopEcomercee.Service.UsuarioService;
import com.topitop.topitopEcomercee.Util.PasswordHasher;

import jakarta.validation.Valid;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final PasswordHasher passwordHasher;

    public AuthController(UsuarioService usuarioService, PasswordHasher passwordHasher) {
        this.usuarioService = usuarioService;
        this.passwordHasher = passwordHasher;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDto loginDto) {
        Optional<UsuarioEntity> usuarioOpt = usuarioService.buscarPorEmail(loginDto.getEmail());

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Usuario no encontrado"));
        }

        UsuarioEntity usuario = usuarioOpt.get();

        // Validar contraseña usando BCrypt
        if (!passwordHasher.matches(loginDto.getPassword(), usuario.getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Contraseña incorrecta"));
        }

        if (!usuario.getActivo()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Usuario inactivo"));
        }

        AuthResponseDto response = AuthResponseDto.builder()
                .usuario(UsuarioMapper.toDto(usuario))
                .token("token-" + usuario.getIdUsuario())
                .expiresIn(3600)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@Valid @RequestBody UsuarioDto dto) {
        if (usuarioService.existeEmail(dto.getEmail())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse("El email ya está registrado"));
        }

        UsuarioEntity entity = UsuarioMapper.toEntity(dto);
        entity.setActivo(true);
        UsuarioEntity guardado = usuarioService.guardar(entity);

        AuthResponseDto response = AuthResponseDto.builder()
                .usuario(UsuarioMapper.toDto(guardado))
                .token("token-" + guardado.getIdUsuario())
                .expiresIn(3600)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    private static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}
