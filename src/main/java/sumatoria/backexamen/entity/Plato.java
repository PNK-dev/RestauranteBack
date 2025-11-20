package sumatoria.backexamen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entidad Plato - Representa un plato del menú del restaurante
 * Mapea la tabla PLATO en la base de datos
 */
@Entity
@Table(name = "plato")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plato {
    
    /**
     * ID único del plato (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Nombre del plato
     * Campo obligatorio
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;
    
    /**
     * Descripción del plato
     */
    @Column(length = 500)
    private String descripcion;
    
    /**
     * Precio del plato
     * Debe ser un valor positivo
     */
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser positivo")
    @Column(nullable = false)
    private Double precio;
    
    /**
     * Lista de pedidos que incluyen este plato
     * Relación One-to-Many con Pedido
     */
    @OneToMany(mappedBy = "plato")
    private List<Pedido> pedidos;
}
