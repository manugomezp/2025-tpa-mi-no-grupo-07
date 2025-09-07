package org.Agregador.models.repository;

import org.Agregador.models.entities.CriteriosPertenencia.CriterioCategoria;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioPertenencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICriterioDePertenenciaRepository extends JpaRepository<CriterioPertenencia, Long> {
    Optional<CriterioPertenencia> findByNombreCriterio(String nombreCriterio);

}