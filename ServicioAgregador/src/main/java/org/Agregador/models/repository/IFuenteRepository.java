package org.Agregador.models.repository;

import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Fuente;

import java.util.List;

public interface IFuenteRepository {
    public Fuente obtenerFuentePorId(Integer id);
    public Fuente obtenerFuentePorRuta(String ruta);
    public Boolean existeFuente(Integer id);
    public List<Fuente> buscarATodos();

}
