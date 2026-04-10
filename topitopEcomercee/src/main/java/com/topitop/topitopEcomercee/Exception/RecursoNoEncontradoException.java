package com.topitop.topitopEcomercee.Exception;

public class RecursoNoEncontradoException extends RuntimeException {
    
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    public RecursoNoEncontradoException(String recurso, Integer id) {
        super(recurso + " no encontrado con id: " + id);
    }
}
