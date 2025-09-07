package org.ServicioEstadisticas.services;

import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;

public interface IEstadisticaService {
    ProvinciaDTO obtenerProvinciaConMasHechos(Long coleccionID);

    ProvinciaDTO obtenerCategoriaConMasHechos();
}
