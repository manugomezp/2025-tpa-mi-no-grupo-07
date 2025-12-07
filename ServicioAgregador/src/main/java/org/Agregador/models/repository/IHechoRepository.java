package org.Agregador.models.repository;

import jakarta.transaction.Transactional;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, Long> {

     // Buscar todos los hechos no eliminados
     List<Hecho> findByEliminadoFalse();

     // Buscar por ID y no eliminado
     Optional<Hecho> findByIdAndEliminadoFalse(Long id);

     // Obtener varios hechos por lista de IDs
     List<Hecho> findByIdIn(List<Long> ids);

     // Obtener ID de hecho dinámico
     Optional<Hecho> findByIdExternoAndFuente_TipoFuente(Long idExterno, TipoFuente tipoFuente);


     // Método que busca en el listado de fuentes pasado:
     @Query("SELECT h FROM Hecho h WHERE h.fuente.id IN :idFuentes AND (h.eliminado = false OR h.eliminado IS NULL)")
     List<Hecho> buscarPorListadoDeFuentes(List<Long> idFuentes);
     // Methodo nuevo para replicar el viejo
     @Query("SELECT h.id FROM Hecho h WHERE h.idExterno = :idExterno AND h.fuente.tipoFuente = org.Agregador.models.entities.Coleccion.TipoFuente.DINAMICA AND (h.eliminado = false OR h.eliminado IS NULL)")
     Long obtenerIdHechoDinamico(Long idExterno);

     // Borrar un hecho dinámico por idExterno (soft delete)
     @Modifying
     @Transactional
     @Query("UPDATE Hecho h SET h.eliminado = true WHERE h.idExterno = :idExterno AND h.fuente.tipoFuente = org.Agregador.models.entities.Coleccion.TipoFuente.DINAMICA")
     void borrarPorIdDinamico(Long idExterno);

    @Query("""
    SELECT h
    FROM Hecho h
    JOIN Fuente f ON h.fuente.id = f.id
    WHERE (:categoria IS NULL OR UPPER(h.categoria.tipo) = :categoria)
      AND (:fechaReporteDesde IS NULL OR FUNCTION('DATE_FORMAT', h.fechaDeCarga, '%Y-%m-%d') >= :fechaReporteDesde)
      AND (:fechaReporteHasta IS NULL OR FUNCTION('DATE_FORMAT', h.fechaDeCarga, '%Y-%m-%d') <= :fechaReporteHasta)
      AND (:fechaAcontecimientoDesde IS NULL OR FUNCTION('DATE_FORMAT', h.fechaDelHecho, '%Y-%m-%d') >= :fechaAcontecimientoDesde)
      AND (:fechaAcontecimientoHasta IS NULL OR FUNCTION('DATE_FORMAT', h.fechaDelHecho, '%Y-%m-%d') <= :fechaAcontecimientoHasta)
      AND (:fechaDelHecho IS NULL OR FUNCTION('DATE_FORMAT', h.fechaDelHecho, '%Y-%m-%d') = :fechaDelHecho)
      AND (:provincia IS NULL OR UPPER(h.ubicacion.provincia) = :provincia)
      AND (:fuente IS NULL OR UPPER(f.nombre) = :fuente)
      AND h.eliminado = false
""")
    Page<Hecho> filtrarPorParametros(
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String fechaDelHecho,
            String provincia,
            String fuente,
            Pageable pageable
    );



     // Borrar hechos por fuente (soft delete)
     List<Hecho> findByFuente(Fuente fuente);

     @Modifying
     @Transactional
     @Query("UPDATE Hecho h SET h.eliminado = true WHERE h.fuente.id = :idFuente")
     void softDeleteByFuenteId(Long idFuente);
}
