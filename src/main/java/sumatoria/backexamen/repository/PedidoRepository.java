package sumatoria.backexamen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sumatoria.backexamen.entity.Pedido;

/**
 * Repositorio para la entidad Pedido
 * Proporciona operaciones CRUD básicas mediante JpaRepository
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
