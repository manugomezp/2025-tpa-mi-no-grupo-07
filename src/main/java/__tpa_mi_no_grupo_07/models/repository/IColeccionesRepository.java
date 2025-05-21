package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Coleccion;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;

import java.util.List;

public interface IColeccionesRepository{
    public void guardar(Coleccion coleccion);
    public void borrar(Coleccion coleccion);
    public List<Coleccion> buscarATodos();
    public Coleccion buscarID(Integer id);
}
