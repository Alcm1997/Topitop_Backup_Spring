package com.topitop.topitopEcomercee.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.topitop.topitopEcomercee.dto.DireccionUsuarioDto;
import com.topitop.topitopEcomercee.Entity.DireccionUsuarioEntity;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Mapper.DireccionUsuarioMapper;
import com.topitop.topitopEcomercee.Service.DireccionUsuarioService;
import com.topitop.topitopEcomercee.Service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/direcciones")
public class DireccionUsuarioController {
    
    private final DireccionUsuarioService direccionService;
    private final UsuarioService usuarioService;

    public DireccionUsuarioController(DireccionUsuarioService direccionService, UsuarioService usuarioService) {
        this.direccionService = direccionService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<DireccionUsuarioDto>> listar() {
        List<DireccionUsuarioDto> direcciones = direccionService.listado().stream()
                .map(DireccionUsuarioMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(direcciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DireccionUsuarioDto> buscarPorId(@PathVariable Integer id) {
        DireccionUsuarioEntity direccion = direccionService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Dirección", id));
        return ResponseEntity.ok(DireccionUsuarioMapper.toDto(direccion));
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<DireccionUsuarioDto>> listarPorUsuario(@PathVariable Integer idUsuario) {
        List<DireccionUsuarioDto> direcciones = direccionService.listarPorUsuario(idUsuario).stream()
                .map(DireccionUsuarioMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(direcciones);
    }

    @PostMapping
    public ResponseEntity<DireccionUsuarioDto> guardar(@Valid @RequestBody DireccionUsuarioDto dto) {
        UsuarioEntity usuario = usuarioService.buscarPorId(dto.getIdUsuario())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", dto.getIdUsuario()));
        
        DireccionUsuarioEntity entity = DireccionUsuarioMapper.toEntity(dto, usuario);
        DireccionUsuarioEntity guardada = direccionService.guardar(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(DireccionUsuarioMapper.toDto(guardada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DireccionUsuarioDto> actualizar(@PathVariable Integer id, @Valid @RequestBody DireccionUsuarioDto dto) {
        DireccionUsuarioEntity existente = direccionService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Dirección", id));
        
        DireccionUsuarioMapper.updateEntity(dto, existente);
        DireccionUsuarioEntity actualizada = direccionService.actualizar(existente);
        return ResponseEntity.ok(DireccionUsuarioMapper.toDto(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        direccionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
