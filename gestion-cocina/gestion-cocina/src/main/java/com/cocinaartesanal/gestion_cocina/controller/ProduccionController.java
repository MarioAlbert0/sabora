package com.cocinaartesanal.gestion_cocina.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cocinaartesanal.gestion_cocina.model.Producto;
import com.cocinaartesanal.gestion_cocina.repository.ProductoRepository;

@RestController
@RequestMapping("/api/produccion") 
public class ProduccionController {

    // repositorio de Producto
    // conexion  con la base de datos de productos.
    private final ProductoRepository productoRepository;

    public ProduccionController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // --- Productos (Inventario) ---

    /**
     * ENDPOINT para crear un nuevo producto en el inventario.
     * URL: POST http://localhost:8080/api/produccion/productos
     */
    @PostMapping("/productos")
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * ENDPOINT para todos los productos del inventario.
     * URL: GET http://localhost:8080/api/produccion/productos
     */
    @GetMapping("/productos")
    public List<Producto> obtenerProductos() {
        return productoRepository.findAll();
    }

    /**
     * ENDPOINT para actualizae  un producto por ejemploo para cambiar el stock.
     * URL: PUT http://localhost:8080/api/produccion/productos/1
     */
    @PutMapping("/productos/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoDetalles) {
        // Busca el producto en la base de datos
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    
                    productoExistente.setNombre(productoDetalles.getNombre());
                    productoExistente.setDescripcion(productoDetalles.getDescripcion());
                    productoExistente.setStock(productoDetalles.getStock());
                    
                    // guardar el producto actualizado
                    Producto actualizado = productoRepository.save(productoExistente);
                    return ResponseEntity.ok(actualizado);
                })
                // Si no lo encuentra devuelve un No Encontrado (404)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * ENDPOINT para eliminar  un producto.
     * URL: DELETE http://localhost:8080/api/produccion/productos/1
     */
    @DeleteMapping("/productos/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(producto -> {
                    productoRepository.delete(producto);
                    return ResponseEntity.ok().build(); // resultado esperado un "OK" (200)
                })
                .orElse(ResponseEntity.notFound().build()); // resuktado esperado "No Encontrado" (404)
    }
}

