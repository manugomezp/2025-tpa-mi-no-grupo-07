package org.ServicioEstadisticas.services;

import org.ServicioEstadisticas.models.dtos.output.EstadisticasDTO;


public interface IEstadisticaService {
    EstadisticasDTO obtenerEstadisticas();
    String obtenerProvinciaConMasHechos(Long coleccionID);
    String obtenerCategoriaConMasHechos();
    String obtenerProvinciaConMasHechosPorCategoria(String categoria);
    Integer obtenerHoraConMasHechosPorCategoria(String categoria);
}
