package sumatoria.backexamen.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sumatoria.backexamen.dto.ClienteDTO;
import sumatoria.backexamen.service.ClienteService;

import java.util.List;

/**
 * Controlador REST para la gestión de Clientes
 * Expone endpoints para operaciones CRUD de clientes
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClienteController {
    
    private final ClienteService clienteService;
    
    /**
     * Obtiene todos los clientes
     * GET /api/clientes
     * @return Lista de todos los clientes
     */
    @GetMapping
    public ResponseEntity<List<ClienteDTO>> getAllClientes() {
        List<ClienteDTO> clientes = clienteService.getAllClientes();
        return ResponseEntity.ok(clientes);
    }
    
    /**
     * Obtiene un cliente por su ID
     * GET /api/clientes/{id}
     * @param id ID del cliente
     * @return Cliente encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> getClienteById(@PathVariable Long id) {
        ClienteDTO cliente = clienteService.getClienteById(id);
        return ResponseEntity.ok(cliente);
    }
    
    /**
     * Crea un nuevo cliente
     * POST /api/clientes
     * @param clienteDTO Datos del cliente a crear
     * @return Cliente creado con status 201
     */
    @PostMapping
    public ResponseEntity<ClienteDTO> createCliente(@Valid @RequestBody ClienteDTO clienteDTO) {
        ClienteDTO createdCliente = clienteService.createCliente(clienteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCliente);
    }
    
    /**
     * Actualiza un cliente existente
     * PUT /api/clientes/{id}
     * @param id ID del cliente a actualizar
     * @param clienteDTO Nuevos datos del cliente
     * @return Cliente actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> updateCliente(
            @PathVariable Long id,
            @Valid @RequestBody ClienteDTO clienteDTO) {
        ClienteDTO updatedCliente = clienteService.updateCliente(id, clienteDTO);
        return ResponseEntity.ok(updatedCliente);
    }
    
    /**
     * Elimina un cliente
     * DELETE /api/clientes/{id}
     * @param id ID del cliente a eliminar
     * @return Status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return ResponseEntity.noContent().build();
    }
}
