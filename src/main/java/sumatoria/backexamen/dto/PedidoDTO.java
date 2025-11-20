package sumatoria.backexamen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para transferencia de datos de Pedido
 * Usado para recibir y enviar información de pedidos en las peticiones HTTP
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    
    /**
     * ID del pedido (null para creación)
     */
    private Long id;
    
    /**
     * Número de mesa
     */
    @NotBlank(message = "El número de mesa es obligatorio")
    private String numeroMesa;
    
    /**
     * ID del cliente asociado
     */
    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;
    
    /**
     * ID del plato solicitado
     */
    @NotNull(message = "El ID del plato es obligatorio")
    private Long platoId;
    
    /**
     * Información del cliente (para respuestas)
     */
    private ClienteDTO cliente;
    
    /**
     * Información del plato (para respuestas)
     */
    private PlatoDTO plato;
}
