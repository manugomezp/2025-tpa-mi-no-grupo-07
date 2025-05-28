package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Coleccion;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;

import java.util.List;

public interface IColeccionesRepository{
    public void guardar(Coleccion coleccion);
    public void borrar(Coleccion coleccion);
    public List<Coleccion> buscarATodos();
    public Coleccion buscarID(Long id);
    public void actualizarColeccion(Coleccion coleccion);
    public Coleccion buscarPorHandle(String handle);
    public Boolean buscarPorTipo(Coleccion coleccion,  TipoFuente tipoFuente);
}
