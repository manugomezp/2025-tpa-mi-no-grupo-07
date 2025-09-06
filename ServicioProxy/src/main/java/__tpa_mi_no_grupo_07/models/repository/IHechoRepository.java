package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IHechoRepository extends JpaRepository<Hecho, Long> {



    @Query("SELECT h FROM Hecho h WHERE h.eliminado = false")
    List<Hecho> buscarATodos();

    @Query("SELECT h FROM Hecho h WHERE h.fuente.id = :fuenteId")
    List<Hecho> buscarPorFuente(@Param("fuenteId") Long fuenteId);

    @Query("SELECT h FROM Hecho h WHERE h.procesado = false")
    List<Hecho> buscarNoProcesados();

    @Query("SELECT CASE WHEN COUNT(h) > 0 THEN TRUE ELSE FALSE END FROM Hecho h WHERE h.fuente.tipo = :tipoFuente")
    Boolean buscarPorTipo(@Param("tipoFuente") TipoFuente tipoFuente);

    @Query("SELECT h FROM Hecho h WHERE h.id IN :ids")
    List<Hecho> devuelveHechos(@Param("ids") List<Long> ids);

}