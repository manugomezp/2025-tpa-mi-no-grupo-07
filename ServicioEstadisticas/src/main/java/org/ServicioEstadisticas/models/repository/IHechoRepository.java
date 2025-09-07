package org.ServicioEstadisticas.models.repository;

import org.ServicioEstadisticas.models.entities.Hecho;

public interface IHechoRepository {
    void guardar(Hecho hecho);
    void eliminar_todos();
}
