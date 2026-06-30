
package com.tehlab.ecommerce.service;

import java.util.List;

import com.tehlab.ecommerce.model.Producto;
import com.tehlab.ecommerce.repository.ProductoRepository;
import com.tehlab.ecommerce.exception.*;
import org.springframework.stereotype.Service;


@Service
public class Pedido {
   
 private final ProductoRepository repository;
   
public Pedido(ProductoRepository repository) {
        this.repository = repository;
    }
    
 public Producto guardarProducto(Producto p) {
       
        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new ProductoNoEncontrado("El nombre del producto no puede estar vacío.");
        }
        
        if (p.getStock() < 0) {
            throw new StockInsuficiente("El stock no puede ser negativo. Se recibió: " + p.getStock());
        }

        return repository.save(p);
    }

    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    public Producto obtenerPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontrado("No se encontró un producto con id " + id));
    }

    
    public Producto actualizar(Integer id, Producto datos) {
        
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (datos.getStock() < 0) {
            throw new StockInsuficiente("El stock no puede ser negativo. Se recibió: " + datos.getStock());
        }

        
        Producto p = obtenerPorId(id);

        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(datos.getCategoria());
        if (datos.getImagenUrl() != null) {
            p.setImagenUrl(datos.getImagenUrl());
        }

        return repository.save(p);
    }

   
    public void eliminar(Integer id) {
        Producto p = obtenerPorId(id);
        repository.delete(p);
    }

     public List<Producto> buscarPorNombre(String nombre) {
        return repository.findByNombreContaining(nombre);
    }

    public List<Producto> buscarPorCategoria(String categoria) {
    return repository.findByCategoriaNombreContainingIgnoreCase(categoria);
}

}