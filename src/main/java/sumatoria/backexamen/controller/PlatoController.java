package sumatoria.backexamen.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sumatoria.backexamen.dto.PlatoDTO;
import sumatoria.backexamen.service.PlatoService;

import java.util.List;

/**
 * Controlador REST para la gestión de Platos
 * Expone endpoints para operaciones CRUD de platos
 */
@RestController
@RequestMapping("/api/platos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PlatoController {
    
    private final PlatoService platoService;
    
    /**
     * Obtiene todos los platos
     * GET /api/platos
     * @return Lista de todos los platos
     */
    @GetMapping
    public ResponseEntity<List<PlatoDTO>> getAllPlatos() {
        List<PlatoDTO> platos = platoService.getAllPlatos();
        return ResponseEntity.ok(platos);
    }
    
    /**
     * Obtiene un plato por su ID
     * GET /api/platos/{id}
     * @param id ID del plato
     * @return Plato encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<PlatoDTO> getPlatoById(@PathVariable Long id) {
        PlatoDTO plato = platoService.getPlatoById(id);
        return ResponseEntity.ok(plato);
    }
    
    /**
     * Crea un nuevo plato
     * POST /api/platos
     * @param platoDTO Datos del plato a crear
     * @return Plato creado con status 201
     */
    @PostMapping
    public ResponseEntity<PlatoDTO> createPlato(@Valid @RequestBody PlatoDTO platoDTO) {
        PlatoDTO createdPlato = platoService.createPlato(platoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPlato);
    }
    
    /**
     * Actualiza un plato existente
     * PUT /api/platos/{id}
     * @param id ID del plato a actualizar
     * @param platoDTO Nuevos datos del plato
     * @return Plato actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<PlatoDTO> updatePlato(
            @PathVariable Long id,
            @Valid @RequestBody PlatoDTO platoDTO) {
        PlatoDTO updatedPlato = platoService.updatePlato(id, platoDTO);
        return ResponseEntity.ok(updatedPlato);
    }
    
    /**
     * Elimina un plato
     * DELETE /api/platos/{id}
     * @param id ID del plato a eliminar
     * @return Status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlato(@PathVariable Long id) {
        platoService.deletePlato(id);
        return ResponseEntity.noContent().build();
    }
}
