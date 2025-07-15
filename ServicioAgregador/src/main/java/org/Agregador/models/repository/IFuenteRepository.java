package org.Agregador.models.repository;

import org.Agregador.models.entities.Coleccion.Fuente;

public interface IFuenteRepository {
    public Fuente obtenerFuentePorId(Integer id);
    public Fuente obtenerFuentePorRuta(String ruta);
    public Boolean existeFuente(Integer id);

}
