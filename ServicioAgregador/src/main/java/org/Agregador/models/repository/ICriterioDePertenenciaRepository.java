package org.Agregador.models.repository;

import org.Agregador.models.entities.CriteriosPertenencia.CriterioPertenencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICriterioDePertenenciaRepository extends JpaRepository<CriterioPertenencia, Long> {
   // Optional<CriterioPertenencia> findByTipo(String nombreCriterio);
    @Query(value = "SELECT * FROM criterio_de_pertenencia c WHERE c.tipo = :tipo", nativeQuery = true)
    Optional<CriterioPertenencia> findByTipo(@Param("tipo") String tipo);

}