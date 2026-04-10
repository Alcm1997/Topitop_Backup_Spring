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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


import com.topitop.topitopEcomercee.dto.ProductoDto;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;
import com.topitop.topitopEcomercee.Entity.SubcategoriaEntity;
import com.topitop.topitopEcomercee.Exception.RecursoNoEncontradoException;
import com.topitop.topitopEcomercee.Mapper.ProductoMapper;
import com.topitop.topitopEcomercee.Service.ProductoService;
import com.topitop.topitopEcomercee.Service.SubcategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    
    private final ProductoService productoService;
    private final SubcategoriaService subcategoriaService;

    public ProductoController(ProductoService productoService, SubcategoriaService subcategoriaService) {
        this.productoService = productoService;
        this.subcategoriaService = subcategoriaService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoDto>> listar() {
        List<ProductoDto> productos = productoService.listado().stream()
                .map(ProductoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> buscarPorId(@PathVariable Integer id) {
        ProductoEntity producto = productoService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
        return ResponseEntity.ok(ProductoMapper.toDto(producto));
    }

    @GetMapping("/subcategoria/{idSubcategoria}")
    public ResponseEntity<List<ProductoDto>> listarPorSubcategoria(@PathVariable Integer idSubcategoria) {
        List<ProductoDto> productos = productoService.listarPorSubcategoria(idSubcategoria).stream()
                .map(ProductoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoDto>> buscarPorNombre(@RequestParam String nombre) {
        List<ProductoDto> productos = productoService.buscarPorNombre(nombre).stream()
                .map(ProductoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<ProductoDto>> listarConStock() {
        List<ProductoDto> productos = productoService.listarConStock().stream()
                .map(ProductoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @PostMapping
    public ResponseEntity<ProductoDto> guardar(@Valid @RequestBody ProductoDto dto) {
        SubcategoriaEntity subcategoria = subcategoriaService.buscarPorId(dto.getIdSubcategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Subcategoría", dto.getIdSubcategoria()));
        
        ProductoEntity entity = ProductoMapper.toEntity(dto, subcategoria);
        ProductoEntity guardado = productoService.guardar(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductoMapper.toDto(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDto> actualizar(@PathVariable Integer id, @Valid @RequestBody ProductoDto dto) {
        ProductoEntity existente = productoService.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
        
        SubcategoriaEntity subcategoria = subcategoriaService.buscarPorId(dto.getIdSubcategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Subcategoría", dto.getIdSubcategoria()));
        
        ProductoMapper.updateEntity(dto, existente, subcategoria);
        ProductoEntity actualizado = productoService.actualizar(existente);
        return ResponseEntity.ok(ProductoMapper.toDto(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
