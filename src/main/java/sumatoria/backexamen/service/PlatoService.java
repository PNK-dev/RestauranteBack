package sumatoria.backexamen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sumatoria.backexamen.dto.PlatoDTO;
import sumatoria.backexamen.entity.Plato;
import sumatoria.backexamen.exception.ResourceNotFoundException;
import sumatoria.backexamen.repository.PlatoRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Platos
 * Contiene la lógica de negocio para operaciones CRUD de platos
 */
@Service
@RequiredArgsConstructor
public class PlatoService {
    
    private final PlatoRepository platoRepository;
    
    /**
     * Obtiene todos los platos
     * @return Lista de PlatoDTO
     */
    @Transactional(readOnly = true)
    public List<PlatoDTO> getAllPlatos() {
        return platoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene un plato por su ID
     * @param id ID del plato
     * @return PlatoDTO encontrado
     * @throws ResourceNotFoundException si no se encuentra el plato
     */
    @Transactional(readOnly = true)
    public PlatoDTO getPlatoById(Long id) {
        Plato plato = platoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plato no encontrado con ID: " + id));
        return convertToDTO(plato);
    }
    
    /**
     * Crea un nuevo plato
     * @param platoDTO Datos del plato a crear
     * @return PlatoDTO del plato creado
     */
    @Transactional
    public PlatoDTO createPlato(PlatoDTO platoDTO) {
        Plato plato = convertToEntity(platoDTO);
        Plato savedPlato = platoRepository.save(plato);
        return convertToDTO(savedPlato);
    }
    
    /**
     * Actualiza un plato existente
     * @param id ID del plato a actualizar
     * @param platoDTO Nuevos datos del plato
     * @return PlatoDTO del plato actualizado
     * @throws ResourceNotFoundException si no se encuentra el plato
     */
    @Transactional
    public PlatoDTO updatePlato(Long id, PlatoDTO platoDTO) {
        Plato plato = platoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plato no encontrado con ID: " + id));
        
        plato.setNombre(platoDTO.getNombre());
        plato.setDescripcion(platoDTO.getDescripcion());
        plato.setPrecio(platoDTO.getPrecio());
        
        Plato updatedPlato = platoRepository.save(plato);
        return convertToDTO(updatedPlato);
    }
    
    /**
     * Elimina un plato por su ID
     * @param id ID del plato a eliminar
     * @throws ResourceNotFoundException si no se encuentra el plato
     */
    @Transactional
    public void deletePlato(Long id) {
        if (!platoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Plato no encontrado con ID: " + id);
        }
        platoRepository.deleteById(id);
    }
    
    /**
     * Convierte una entidad Plato a PlatoDTO
     * @param plato Entidad a convertir
     * @return PlatoDTO
     */
    private PlatoDTO convertToDTO(Plato plato) {
        return new PlatoDTO(
                plato.getId(),
                plato.getNombre(),
                plato.getDescripcion(),
                plato.getPrecio()
        );
    }
    
    /**
     * Convierte un PlatoDTO a entidad Plato
     * @param platoDTO DTO a convertir
     * @return Entidad Plato
     */
    private Plato convertToEntity(PlatoDTO platoDTO) {
        Plato plato = new Plato();
        plato.setNombre(platoDTO.getNombre());
        plato.setDescripcion(platoDTO.getDescripcion());
        plato.setPrecio(platoDTO.getPrecio());
        return plato;
    }
}
