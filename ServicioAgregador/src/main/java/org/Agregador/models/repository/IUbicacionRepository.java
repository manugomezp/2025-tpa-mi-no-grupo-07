package org.Agregador.models.repository;

import org.Agregador.models.entities.Coleccion.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUbicacionRepository extends JpaRepository<Ubicacion, Long> {
}

