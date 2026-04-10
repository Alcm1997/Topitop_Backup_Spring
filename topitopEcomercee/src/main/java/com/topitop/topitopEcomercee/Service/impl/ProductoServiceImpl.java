package com.topitop.topitopEcomercee.Service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.topitop.topitopEcomercee.Entity.ProductoEntity;
import com.topitop.topitopEcomercee.Repository.ProductoRepository;
import com.topitop.topitopEcomercee.Service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {
    
    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public Optional<ProductoEntity> buscarPorId(Integer id) {
        Optional<ProductoEntity> producto = productoRepository.findById(id);
        if (producto.isPresent() && !producto.get().getActivo()) {
            return Optional.empty();
        }
        return producto;
    }

    @Override
    public List<ProductoEntity> listado() {
        return productoRepository.findByActivo(true);
    }

    @Override
    public List<ProductoEntity> listarPorSubcategoria(Integer idSubcategoria) {
        return productoRepository.findBySubcategoriaIdSubcategoriaAndActivo(idSubcategoria, true);
    }

    @Override
    public List<ProductoEntity> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCaseAndActivo(nombre, true);
    }

    @Override
    public List<ProductoEntity> listarConStock() {
        return productoRepository.findByStockGreaterThanAndActivo(0, true);
    }

    @Override
    public ProductoEntity guardar(ProductoEntity entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("Los datos del producto son requeridos");
        }
        if (entidad.getNombre() == null || entidad.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (entidad.getPrecio() == null) {
            throw new IllegalArgumentException("El precio del producto es obligatorio");
        }
        if (entidad.getStock() == null || entidad.getStock() < 0) {
            throw new IllegalArgumentException("El stock debe ser mayor o igual a 0");
        }
        if (entidad.getSubcategoria() == null) {
            throw new IllegalArgumentException("La subcategoría es obligatoria");
        }
        if (entidad.getActivo() == null) {
            entidad.setActivo(true);
        }
        return productoRepository.save(entidad);
    }

    @Override
    public ProductoEntity actualizar(ProductoEntity entidad) {
        if (entidad == null || entidad.getIdProducto() == null) {
            throw new IllegalArgumentException("Id de producto requerido para actualizar");
        }
        Optional<ProductoEntity> productoExistente = productoRepository.findById(entidad.getIdProducto());
        if (productoExistente.isEmpty() || !productoExistente.get().getActivo()) {
            throw new IllegalArgumentException("Producto no encontrado con id: " + entidad.getIdProducto());
        }
        return productoRepository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<ProductoEntity> producto = productoRepository.findById(id);
        if (producto.isEmpty() || !producto.get().getActivo()) {
            throw new IllegalArgumentException("Producto no encontrado con id: " + id);
        }
        ProductoEntity productoADesactivar = producto.get();
        productoADesactivar.setActivo(false);
        productoRepository.save(productoADesactivar);
    }
}
