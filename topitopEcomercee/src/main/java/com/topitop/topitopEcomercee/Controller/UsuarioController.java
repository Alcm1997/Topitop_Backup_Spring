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

import com.topitop.topitopEcomercee.dto.UsuarioDto;
import com.topitop.topitopEcomercee.Entity.UsuarioEntity;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Mapper.UsuarioMapper;
import com.topitop.topitopEcomercee.Service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listar() {
        List<UsuarioDto> usuarios = usuarioService.listado().stream()
                .map(UsuarioMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> buscarPorId(@PathVariable Integer id) {
        UsuarioEntity usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));
        return ResponseEntity.ok(UsuarioMapper.toDto(usuario));
    }

    @PostMapping
    public ResponseEntity<UsuarioDto> crear(@Valid @RequestBody UsuarioDto dto) {
        UsuarioEntity entity = UsuarioMapper.toEntity(dto);
        UsuarioEntity guardado = usuarioService.guardar(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioMapper.toDto(guardado));
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioDto> registrar(@Valid @RequestBody UsuarioDto dto) {
        UsuarioEntity entity = UsuarioMapper.toEntity(dto);
        UsuarioEntity guardado = usuarioService.guardar(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioMapper.toDto(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDto> actualizar(@PathVariable Integer id, @Valid @RequestBody UsuarioDto dto) {
        UsuarioEntity existente = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));
        
        UsuarioMapper.updateEntity(dto, existente);
        UsuarioEntity actualizado = usuarioService.actualizar(existente);
        return ResponseEntity.ok(UsuarioMapper.toDto(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
