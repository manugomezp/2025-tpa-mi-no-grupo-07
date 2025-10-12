package org.Agregador.models.repository;

import jakarta.transaction.Transactional;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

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


     // Methodo nuevo para replicar el viejo
     @Query("SELECT h.id FROM Hecho h WHERE h.idExterno = :idExterno AND h.fuente.tipoFuente = org.Agregador.models.entities.Coleccion.TipoFuente.DINAMICA AND (h.eliminado = false OR h.eliminado IS NULL)")
     Long obtenerIdHechoDinamico(Long idExterno);

     // Borrar un hecho dinámico por idExterno (soft delete)
     @Modifying
     @Transactional
     @Query("UPDATE Hecho h SET h.eliminado = true WHERE h.idExterno = :idExterno AND h.fuente.tipoFuente = org.Agregador.models.entities.Coleccion.TipoFuente.DINAMICA")
     void borrarPorIdDinamico(Long idExterno);



     // Borrar hechos por fuente (soft delete)
     List<Hecho> findByFuente(Fuente fuente);

     @Modifying
     @Transactional
     @Query("UPDATE Hecho h SET h.eliminado = true WHERE h.fuente.id = :idFuente")
     void softDeleteByFuenteId(Long idFuente);
}
