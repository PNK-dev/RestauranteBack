package sumatoria.backexamen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sumatoria.backexamen.dto.ClienteDTO;
import sumatoria.backexamen.dto.PedidoDTO;
import sumatoria.backexamen.dto.PlatoDTO;
import sumatoria.backexamen.entity.Cliente;
import sumatoria.backexamen.entity.Pedido;
import sumatoria.backexamen.entity.Plato;
import sumatoria.backexamen.exception.ResourceNotFoundException;
import sumatoria.backexamen.repository.ClienteRepository;
import sumatoria.backexamen.repository.PedidoRepository;
import sumatoria.backexamen.repository.PlatoRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de Pedidos
 * Contiene la lógica de negocio para operaciones CRUD de pedidos
 */
@Service
@RequiredArgsConstructor
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final PlatoRepository platoRepository;
    
    /**
     * Obtiene todos los pedidos
     * @return Lista de PedidoDTO con información completa de cliente y plato
     */
    @Transactional(readOnly = true)
    public List<PedidoDTO> getAllPedidos() {
        return pedidoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene un pedido por su ID
     * @param id ID del pedido
     * @return PedidoDTO encontrado
     * @throws ResourceNotFoundException si no se encuentra el pedido
     */
    @Transactional(readOnly = true)
    public PedidoDTO getPedidoById(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        return convertToDTO(pedido);
    }
    
    /**
     * Crea un nuevo pedido
     * @param pedidoDTO Datos del pedido a crear
     * @return PedidoDTO del pedido creado
     * @throws ResourceNotFoundException si no se encuentra el cliente o plato
     */
    @Transactional
    public PedidoDTO createPedido(PedidoDTO pedidoDTO) {
        // Busca el cliente
        Cliente cliente = clienteRepository.findById(pedidoDTO.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));
        
        // Busca el plato
        Plato plato = platoRepository.findById(pedidoDTO.getPlatoId())
                .orElseThrow(() -> new ResourceNotFoundException("Plato no encontrado con ID: " + pedidoDTO.getPlatoId()));
        
        // Crea el pedido
        Pedido pedido = new Pedido();
        pedido.setNumeroMesa(pedidoDTO.getNumeroMesa());
        pedido.setCliente(cliente);
        pedido.setPlato(plato);
        
        Pedido savedPedido = pedidoRepository.save(pedido);
        return convertToDTO(savedPedido);
    }
    
    /**
     * Actualiza un pedido existente
     * @param id ID del pedido a actualizar
     * @param pedidoDTO Nuevos datos del pedido
     * @return PedidoDTO del pedido actualizado
     * @throws ResourceNotFoundException si no se encuentra el pedido, cliente o plato
     */
    @Transactional
    public PedidoDTO updatePedido(Long id, PedidoDTO pedidoDTO) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        
        // Busca el cliente
        Cliente cliente = clienteRepository.findById(pedidoDTO.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));
        
        // Busca el plato
        Plato plato = platoRepository.findById(pedidoDTO.getPlatoId())
                .orElseThrow(() -> new ResourceNotFoundException("Plato no encontrado con ID: " + pedidoDTO.getPlatoId()));
        
        // Actualiza el pedido
        pedido.setNumeroMesa(pedidoDTO.getNumeroMesa());
        pedido.setCliente(cliente);
        pedido.setPlato(plato);
        
        Pedido updatedPedido = pedidoRepository.save(pedido);
        return convertToDTO(updatedPedido);
    }
    
    /**
     * Elimina un pedido por su ID
     * @param id ID del pedido a eliminar
     * @throws ResourceNotFoundException si no se encuentra el pedido
     */
    @Transactional
    public void deletePedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pedido no encontrado con ID: " + id);
        }
        pedidoRepository.deleteById(id);
    }
    
    /**
     * Convierte una entidad Pedido a PedidoDTO
     * Incluye información completa del cliente y plato
     * @param pedido Entidad a convertir
     * @return PedidoDTO
     */
    private PedidoDTO convertToDTO(Pedido pedido) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId(pedido.getId());
        dto.setNumeroMesa(pedido.getNumeroMesa());
        dto.setClienteId(pedido.getCliente().getId());
        dto.setPlatoId(pedido.getPlato().getId());
        
        // Incluye información del cliente
        ClienteDTO clienteDTO = new ClienteDTO(
                pedido.getCliente().getId(),
                pedido.getCliente().getNombre(),
                pedido.getCliente().getTelefono()
        );
        dto.setCliente(clienteDTO);
        
        // Incluye información del plato
        PlatoDTO platoDTO = new PlatoDTO(
                pedido.getPlato().getId(),
                pedido.getPlato().getNombre(),
                pedido.getPlato().getDescripcion(),
                pedido.getPlato().getPrecio()
        );
        dto.setPlato(platoDTO);
        
        return dto;
    }
}
