package org.ServicioEstadisticas.models.repository;

import org.ServicioEstadisticas.models.entities.Provincia;

import java.util.List;

public interface IProvinciaRepository {
    public List<Provincia>  get_all();
}
