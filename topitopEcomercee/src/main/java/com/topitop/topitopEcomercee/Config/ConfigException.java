package com.topitop.topitopEcomercee.Config;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.topitop.topitopEcomercee.Exception.CarritoVacioException;
import com.topitop.topitopEcomercee.Exception.DatosInvalidosException;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Exception.StockInsuficienteException;
import com.topitop.topitopEcomercee.Exception.UsuarioExistenteException;

@RestControllerAdvice
public class ConfigException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarErroresValidacion(MethodArgumentNotValidException ex) {
        
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String campo = error.getField();
            String mensaje = error.getDefaultMessage();
            errores.put(campo, mensaje);
        });
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Errores de validación");
        response.put("errores", errores);
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> manejarRecursoNoEncontrado(RecursoNoEncontradoException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Recurso no encontrado");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DatosInvalidosException.class)
    public ResponseEntity<Map<String, Object>> manejarDatosInvalidos(DatosInvalidosException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Datos inválidos");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<Map<String, Object>> manejarStockInsuficiente(StockInsuficienteException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Stock insuficiente");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(UsuarioExistenteException.class)
    public ResponseEntity<Map<String, Object>> manejarUsuarioExistente(UsuarioExistenteException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Usuario ya existe");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(CarritoVacioException.class)
    public ResponseEntity<Map<String, Object>> manejarCarritoVacio(CarritoVacioException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Carrito vacío");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> manejarArgumentoIlegal(IllegalArgumentException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Argumento inválido");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> manejarErrorIntegridadDatos(org.springframework.dao.DataIntegrityViolationException ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Error de integridad de datos");
        response.put("detalle", "Los datos violan restricciones de la base de datos");
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarErrorGeneral(Exception ex) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Error interno del servidor");
        response.put("detalle", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
