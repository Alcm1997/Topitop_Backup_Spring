package com.topitop.topitopEcomercee.Exception;

public class DatosInvalidosException extends RuntimeException {
    
    private String campo;

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }

    public DatosInvalidosException(String campo, String mensaje) {
        super("Error en campo '" + campo + "': " + mensaje);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
