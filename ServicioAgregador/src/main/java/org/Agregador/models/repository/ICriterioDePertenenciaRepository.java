package org.Agregador.models.repository;

import org.Agregador.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICriterioDePertenenciaRepository extends JpaRepository<CriterioDePertenencia, Long> {

    // Buscar por nombre normalizado
    Optional<CriterioDePertenencia> findByNombre(String normalizado);

}
