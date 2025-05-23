package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioDePertenencia;

public interface ICriterioDePertenenciaRepository {
    public void guardar(CriterioDePertenencia criterioDePertenencia);
    public void borrar(CriterioDePertenencia criterioDePertenencia);
    public CriterioDePertenencia buscarID(Long id);
}
