package org.ServicioEstadisticas.models.repository;

import org.ServicioEstadisticas.models.entities.Hecho;
import org.ServicioEstadisticas.models.entities.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, Long> {

    @Query("SELECT h.provincia FROM Hecho h WHERE h.coleccion = :coleccionId " +
            "GROUP BY h.provincia ORDER BY COUNT(h) DESC LIMIT 1")
    Provincia obtenerProvinciaConMasHechos(Long coleccionId);

    @Query("SELECT h.categoria FROM Hecho h GROUP BY h.categoria ORDER BY COUNT(h) DESC LIMIT 1")
    String obtenerCategoriaConMasHechos();

    @Query("SELECT h.provincia FROM Hecho h WHERE h.categoria = :categoria " +
            "GROUP BY h.provincia ORDER BY COUNT(h) DESC LIMIT 1")
    Provincia obtenerProvinciaConMasHechosPorCategoria(String categoria);

    @Query("SELECT HOUR(h.fechaDelHecho) FROM Hecho h WHERE h.categoria = :categoria " +
            "GROUP BY HOUR(h.fechaDelHecho) ORDER BY COUNT(h) DESC LIMIT 1")
    Integer obtenerHoraConMasHechosPorCategoria(String categoria);
}
