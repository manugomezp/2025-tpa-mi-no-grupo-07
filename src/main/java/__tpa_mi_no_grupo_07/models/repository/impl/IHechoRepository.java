package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;

public interface IHechoRepository {
    // public Hecho buscarPor(Long id);
    public void guardar(Hecho hecho);
    public void borrar(Hecho hecho);
    //public List<Hecho> buscarATodos();
}