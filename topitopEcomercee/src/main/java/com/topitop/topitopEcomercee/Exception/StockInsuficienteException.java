package com.topitop.topitopEcomercee.Exception;

public class StockInsuficienteException extends RuntimeException {
    
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }

    public StockInsuficienteException(Integer idProducto, Integer stockDisponible, Integer cantidadSolicitada) {
        super("Stock insuficiente para el producto " + idProducto + 
              ". Disponible: " + stockDisponible + ", Solicitado: " + cantidadSolicitada);
    }
}
