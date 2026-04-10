package com.topitop.topitopEcomercee.Util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Utilidad para hashear y validar contraseñas usando BCrypt
 */
@Component
public class PasswordHasher {
    
    private final BCryptPasswordEncoder encoder;

    public PasswordHasher() {
        this.encoder = new BCryptPasswordEncoder();
    }

    /**
     * Hashea una contraseña en texto plano
     * @param plainPassword Contraseña sin hashear
     * @return Contraseña hasheada
     */
    public String hashPassword(String plainPassword) {
        if (plainPassword == null || plainPassword.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía");
        }
        return encoder.encode(plainPassword);
    }

    /**
     * Valida que una contraseña en texto plano coincida con su versión hasheada
     * @param plainPassword Contraseña en texto plano
     * @param hashedPassword Contraseña hasheada almacenada
     * @return true si coinciden, false si no
     */
    public boolean matches(String plainPassword, String hashedPassword) {
        return encoder.matches(plainPassword, hashedPassword);
    }
}
