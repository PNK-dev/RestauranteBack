package sumatoria.backexamen.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para transferencia de datos de Cliente
 * Usado para recibir y enviar información de clientes en las peticiones HTTP
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDTO {
    
    /**
     * ID del cliente (null para creación)
     */
    private Long id;
    
    /**
     * Nombre del cliente
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    /**
     * Teléfono del cliente
     */
    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;
}
