


package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.TipoFuente;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, Long> {

    // Buscar todos los hechos no eliminados
    List<Hecho> findByEliminadoFalse();

    // Buscar por ID y no eliminado
    Optional<Hecho> findByIdAndEliminadoFalse(Long id);

    // Buscar hechos por fuente
    List<Hecho> findByFuente_Id(Long fuenteId);

    // Buscar hechos no procesados
    List<Hecho> findByProcesadoFalse();

    // Verificar si existe un hecho con una fuente de cierto tipo
    boolean existsByFuente_Tipo(TipoFuente tipoFuente);

    // Obtener varios hechos por IDs
    List<Hecho> findByIdIn(List<Long> ids);

    // Soft delete por ID
    @Modifying
    @Transactional
    @Query("UPDATE Hecho h SET h.eliminado = true WHERE h.id = :hechoId")
    void softDeleteById(Long hechoId);
}
