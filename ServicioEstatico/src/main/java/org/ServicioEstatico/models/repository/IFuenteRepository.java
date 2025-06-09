package org.ServicioEstatico.models.repository;

import org.ServicioEstatico.models.entities.Fuente;

public interface IFuenteRepository {
    public void guardar(Fuente fuente);
    public void borrar(Fuente fuente);
}
