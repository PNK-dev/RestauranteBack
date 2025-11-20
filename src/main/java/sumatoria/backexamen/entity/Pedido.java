package sumatoria.backexamen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad Pedido - Representa un pedido realizado por un cliente
 * Mapea la tabla PEDIDO en la base de datos
 */
@Entity
@Table(name = "pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    
    /**
     * ID único del pedido (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Número de mesa del pedido
     * Campo obligatorio
     */
    @NotBlank(message = "El número de mesa es obligatorio")
    @Column(name = "numero_mesa", nullable = false)
    private String numeroMesa;
    
    /**
     * Cliente que realizó el pedido (Foreign Key)
     * Relación Many-to-One con Cliente
     */
    @NotNull(message = "El cliente es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    
    /**
     * Plato solicitado en el pedido (Foreign Key)
     * Relación Many-to-One con Plato
     */
    @NotNull(message = "El plato es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plato_id", nullable = false)
    private Plato plato;
}
