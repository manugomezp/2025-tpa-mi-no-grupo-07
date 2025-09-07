package org.ServicioDinamico.models.repository;

import org.ServicioDinamico.models.entities.Hechos.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUbicacionRepository extends JpaRepository<Ubicacion, Long> {
}
