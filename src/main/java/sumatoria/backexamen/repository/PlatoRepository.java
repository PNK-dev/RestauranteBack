package sumatoria.backexamen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sumatoria.backexamen.entity.Plato;

/**
 * Repositorio para la entidad Plato
 * Proporciona operaciones CRUD básicas mediante JpaRepository
 */
@Repository
public interface PlatoRepository extends JpaRepository<Plato, Long> {
}
