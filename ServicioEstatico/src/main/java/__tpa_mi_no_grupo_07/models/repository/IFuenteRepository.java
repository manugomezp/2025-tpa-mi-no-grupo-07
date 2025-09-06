package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IFuenteRepository extends JpaRepository<Fuente, Long> {

    // Guardar y devolver ID
    default Long guardar(Fuente fuente) {
        return save(fuente).getId();
    }
}
