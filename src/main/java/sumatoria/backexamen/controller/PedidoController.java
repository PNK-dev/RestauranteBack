package sumatoria.backexamen.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sumatoria.backexamen.dto.PedidoDTO;
import sumatoria.backexamen.service.PedidoService;

import java.util.List;

/**
 * Controlador REST para la gestión de Pedidos
 * Expone endpoints para operaciones CRUD de pedidos
 */
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PedidoController {
    
    private final PedidoService pedidoService;
    
    /**
     * Obtiene todos los pedidos
     * GET /api/pedidos
     * @return Lista de todos los pedidos con información de cliente y plato
     */
    @GetMapping
    public ResponseEntity<List<PedidoDTO>> getAllPedidos() {
        List<PedidoDTO> pedidos = pedidoService.getAllPedidos();
        return ResponseEntity.ok(pedidos);
    }
    
    /**
     * Obtiene un pedido por su ID
     * GET /api/pedidos/{id}
     * @param id ID del pedido
     * @return Pedido encontrado con información completa
     */
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> getPedidoById(@PathVariable Long id) {
        PedidoDTO pedido = pedidoService.getPedidoById(id);
        return ResponseEntity.ok(pedido);
    }
    
    /**
     * Crea un nuevo pedido
     * POST /api/pedidos
     * @param pedidoDTO Datos del pedido a crear
     * @return Pedido creado con status 201
     */
    @PostMapping
    public ResponseEntity<PedidoDTO> createPedido(@Valid @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO createdPedido = pedidoService.createPedido(pedidoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPedido);
    }
    
    /**
     * Actualiza un pedido existente
     * PUT /api/pedidos/{id}
     * @param id ID del pedido a actualizar
     * @param pedidoDTO Nuevos datos del pedido
     * @return Pedido actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<PedidoDTO> updatePedido(
            @PathVariable Long id,
            @Valid @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO updatedPedido = pedidoService.updatePedido(id, pedidoDTO);
        return ResponseEntity.ok(updatedPedido);
    }
    
    /**
     * Elimina un pedido
     * DELETE /api/pedidos/{id}
     * @param id ID del pedido a eliminar
     * @return Status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePedido(@PathVariable Long id) {
        pedidoService.deletePedido(id);
        return ResponseEntity.noContent().build();
    }
}
