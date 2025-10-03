package org.ServicioEstadisticas.models.repository;

import org.ServicioEstadisticas.models.entities.Hecho;
import org.ServicioEstadisticas.models.entities.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IProvinciaRepository extends JpaRepository<Provincia, Long> {

}
