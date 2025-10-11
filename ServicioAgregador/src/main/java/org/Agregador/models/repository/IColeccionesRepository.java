package org.Agregador.models.repository;

import org.Agregador.models.entities.Coleccion.Coleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IColeccionesRepository extends JpaRepository<Coleccion, Long> {

    // Buscar por handle
    Optional<Coleccion> findByHandle(String handle);



}
