package __tpa_mi_no_grupo_07.models.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;


@Repository
public interface IFuenteRepository extends JpaRepository<Fuente, Long> {
    // public Long guardar(Fuente fuente);
    // public void borrar(Fuente fuente);
    // public List<Fuente> buscarATodos();
    // public Fuente buscarPorID(Long id);

    Fuente findFuenteByRuta(String ruta);
    Fuente findFuenteById(Long id);
    
}
