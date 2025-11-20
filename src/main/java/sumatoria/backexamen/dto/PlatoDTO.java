package sumatoria.backexamen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para transferencia de datos de Plato
 * Usado para recibir y enviar información de platos en las peticiones HTTP
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlatoDTO {
    
    /**
     * ID del plato (null para creación)
     */
    private Long id;
    
    /**
     * Nombre del plato
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    /**
     * Descripción del plato
     */
    private String descripcion;
    
    /**
     * Precio del plato
     */
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser positivo")
    private Double precio;
}
