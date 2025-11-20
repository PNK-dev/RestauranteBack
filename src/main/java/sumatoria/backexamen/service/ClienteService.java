package sumatoria.backexamen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sumatoria.backexamen.dto.ClienteDTO;
import sumatoria.backexamen.entity.Cliente;
import sumatoria.backexamen.exception.ResourceNotFoundException;
import sumatoria.backexamen.repository.ClienteRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Clientes
 * Contiene la lógica de negocio para operaciones CRUD de clientes
 */
@Service
@RequiredArgsConstructor
public class ClienteService {
    
    private final ClienteRepository clienteRepository;
    
    /**
     * Obtiene todos los clientes
     * @return Lista de ClienteDTO
     */
    @Transactional(readOnly = true)
    public List<ClienteDTO> getAllClientes() {
        return clienteRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene un cliente por su ID
     * @param id ID del cliente
     * @return ClienteDTO encontrado
     * @throws ResourceNotFoundException si no se encuentra el cliente
     */
    @Transactional(readOnly = true)
    public ClienteDTO getClienteById(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
        return convertToDTO(cliente);
    }
    
    /**
     * Crea un nuevo cliente
     * @param clienteDTO Datos del cliente a crear
     * @return ClienteDTO del cliente creado
     */
    @Transactional
    public ClienteDTO createCliente(ClienteDTO clienteDTO) {
        Cliente cliente = convertToEntity(clienteDTO);
        Cliente savedCliente = clienteRepository.save(cliente);
        return convertToDTO(savedCliente);
    }
    
    /**
     * Actualiza un cliente existente
     * @param id ID del cliente a actualizar
     * @param clienteDTO Nuevos datos del cliente
     * @return ClienteDTO del cliente actualizado
     * @throws ResourceNotFoundException si no se encuentra el cliente
     */
    @Transactional
    public ClienteDTO updateCliente(Long id, ClienteDTO clienteDTO) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
        
        cliente.setNombre(clienteDTO.getNombre());
        cliente.setTelefono(clienteDTO.getTelefono());
        
        Cliente updatedCliente = clienteRepository.save(cliente);
        return convertToDTO(updatedCliente);
    }
    
    /**
     * Elimina un cliente por su ID
     * @param id ID del cliente a eliminar
     * @throws ResourceNotFoundException si no se encuentra el cliente
     */
    @Transactional
    public void deleteCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente no encontrado con ID: " + id);
        }
        clienteRepository.deleteById(id);
    }
    
    /**
     * Convierte una entidad Cliente a ClienteDTO
     * @param cliente Entidad a convertir
     * @return ClienteDTO
     */
    private ClienteDTO convertToDTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getTelefono()
        );
    }
    
    /**
     * Convierte un ClienteDTO a entidad Cliente
     * @param clienteDTO DTO a convertir
     * @return Entidad Cliente
     */
    private Cliente convertToEntity(ClienteDTO clienteDTO) {
        Cliente cliente = new Cliente();
        cliente.setNombre(clienteDTO.getNombre());
        cliente.setTelefono(clienteDTO.getTelefono());
        return cliente;
    }
}
