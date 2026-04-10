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

import com.topitop.topitopEcomercee.dto.SubcategoriaDto;
import com.topitop.topitopEcomercee.Entity.CategoriaEntity;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Mapper.SubcategoriaMapper;
import com.topitop.topitopEcomercee.Service.CategoriaService;
import com.topitop.topitopEcomercee.Service.SubcategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/subcategorias")
public class SubcategoriaController {
    
    private final SubcategoriaService subcategoriaService;
    private final CategoriaService categoriaService;

    public SubcategoriaController(SubcategoriaService subcategoriaService, CategoriaService categoriaService) {
        this.subcategoriaService = subcategoriaService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<SubcategoriaDto>> listar() {
        List<SubcategoriaDto> subcategorias = subcategoriaService.listado().stream()
                .map(SubcategoriaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(subcategorias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubcategoriaDto> buscarPorId(@PathVariable Integer id) {
        SubcategoriaEntity subcategoria = subcategoriaService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Subcategoría", id));
        return ResponseEntity.ok(SubcategoriaMapper.toDto(subcategoria));
    }

    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<SubcategoriaDto>> listarPorCategoria(@PathVariable Integer idCategoria) {
        List<SubcategoriaDto> subcategorias = subcategoriaService.listarPorCategoria(idCategoria).stream()
                .map(SubcategoriaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(subcategorias);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<SubcategoriaDto>> buscarPorNombre(@RequestParam String nombre) {
        List<SubcategoriaDto> subcategorias = subcategoriaService.buscarPorNombre(nombre).stream()
                .map(SubcategoriaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(subcategorias);
    }

    @PostMapping
    public ResponseEntity<SubcategoriaDto> guardar(@Valid @RequestBody SubcategoriaDto dto) {
        CategoriaEntity categoria = categoriaService.buscarPorId(dto.getIdCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", dto.getIdCategoria()));
        
        SubcategoriaEntity entity = SubcategoriaMapper.toEntity(dto, categoria);
        SubcategoriaEntity guardada = subcategoriaService.guardar(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(SubcategoriaMapper.toDto(guardada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubcategoriaDto> actualizar(@PathVariable Integer id, @Valid @RequestBody SubcategoriaDto dto) {
        SubcategoriaEntity existente = subcategoriaService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Subcategoría", id));
        
        CategoriaEntity categoria = categoriaService.buscarPorId(dto.getIdCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", dto.getIdCategoria()));
        
        SubcategoriaMapper.updateEntity(dto, existente, categoria);
        SubcategoriaEntity actualizada = subcategoriaService.actualizar(existente);
        return ResponseEntity.ok(SubcategoriaMapper.toDto(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        subcategoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
