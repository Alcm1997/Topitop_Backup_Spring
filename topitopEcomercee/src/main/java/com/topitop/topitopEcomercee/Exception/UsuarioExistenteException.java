package com.topitop.topitopEcomercee.Exception;

public class UsuarioExistenteException extends RuntimeException {
    
    public UsuarioExistenteException(String mensaje) {
        super(mensaje);
    }

    public UsuarioExistenteException(String email, boolean porEmail) {
        super("Ya existe un usuario registrado con el email: " + email);
    }
}
