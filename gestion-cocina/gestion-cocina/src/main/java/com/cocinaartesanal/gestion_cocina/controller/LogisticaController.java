package com.cocinaartesanal.gestion_cocina.controller;

import com.cocinaartesanal.gestion_cocina.model.Pedido;
import com.cocinaartesanal.gestion_cocina.repository.PedidoRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logistica") 
public class LogisticaController {

    // Repositorio d pedido
    private final PedidoRepository pedidoRepository;

    public LogisticaController(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // --- (Entregas) ---

    /**
     * ENDPOINT PARA CREAR un nuevo pedido.
     * URL: POST http://localhost:8080/api/logistica/pedidos
     */
    @PostMapping("/pedidos")
    public Pedido crearPedido(@RequestBody Pedido pedido) {
        // Al crear un pedido, por defecto su estado será "Pendiente"
        if (pedido.getEstado() == null || pedido.getEstado().isEmpty()) {
            pedido.setEstado("Pendiente");
        }
        return pedidoRepository.save(pedido);
    }

    /**
     * ENDPOOINT para  todos los pedidos.
     * URL: GET http://localhost:8080/api/logistica/pedidos
     */
    @GetMapping("/pedidos")
    public List<Pedido> obtenerPedidos() {
        return pedidoRepository.findAll();
    }

    /**
     * ENDPOINT PARA ACTUALIZAR un pedido 
     * URL: PUT http://localhost:8080/api/logistica/pedidos/1
     */
    @PutMapping("/pedidos/{id}")
    public ResponseEntity<Pedido> actualizarEstadoPedido(@PathVariable Long id, @RequestBody Pedido pedidoDetalles) {
        
        return pedidoRepository.findById(id)
                .map(pedidoExistente -> {
                    // Actualizamos solo los campos que nos interesan de la logística
                    pedidoExistente.setEstado(pedidoDetalles.getEstado()); // por ej: "En ruta", "Entregado"
                    pedidoExistente.setDireccionEntrega(pedidoDetalles.getDireccionEntrega());
                    pedidoExistente.setFechaEntrega(pedidoDetalles.getFechaEntrega());
                    
                    Pedido actualizado = pedidoRepository.save(pedidoExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * ENDPOINT PARA ELIMINAR/CANCELAR un pedido.
     * URL: DELETE http://localhost:8080/api/logistica/pedidos/1
     */
    @DeleteMapping("/pedidos/{id}")
    public ResponseEntity<?> eliminarPedido(@PathVariable Long id) {
        return pedidoRepository.findById(id)
                .map(pedido -> {
                    pedidoRepository.delete(pedido);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
