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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.topitop.topitopEcomercee.dto.CategoriaDto;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Mapper.CategoriaMapper;
import com.topitop.topitopEcomercee.Service.CategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDto>> listar() {
        List<CategoriaDto> categorias = categoriaService.listado().stream()
                .map(CategoriaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(categorias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> buscarPorId(@PathVariable Integer id) {
        CategoriaEntity categoria = categoriaService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", id));
        return ResponseEntity.ok(CategoriaMapper.toDto(categoria));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<CategoriaDto>> buscarPorNombre(@RequestParam String nombre) {
        List<CategoriaDto> categorias = categoriaService.buscarPorNombre(nombre).stream()
                .map(CategoriaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(categorias);
    }

    @PostMapping
    public ResponseEntity<CategoriaDto> guardar(@Valid @RequestBody CategoriaDto dto) {
        CategoriaEntity entity = CategoriaMapper.toEntity(dto);
        CategoriaEntity guardada = categoriaService.guardar(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoriaMapper.toDto(guardada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDto> actualizar(@PathVariable Integer id, @Valid @RequestBody CategoriaDto dto) {
        CategoriaEntity existente = categoriaService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", id));

        CategoriaMapper.updateEntity(dto, existente);
        CategoriaEntity actualizada = categoriaService.actualizar(existente);
        return ResponseEntity.ok(CategoriaMapper.toDto(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
