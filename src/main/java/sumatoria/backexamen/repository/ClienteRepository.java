package sumatoria.backexamen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sumatoria.backexamen.entity.Cliente;

/**
 * Repositorio para la entidad Cliente
 * Proporciona operaciones CRUD básicas mediante JpaRepository
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
