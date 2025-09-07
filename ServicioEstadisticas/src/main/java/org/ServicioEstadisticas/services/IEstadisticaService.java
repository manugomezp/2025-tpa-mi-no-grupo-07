package org.ServicioEstadisticas.services;

import org.ServicioEstadisticas.models.dtos.output.CategoriaDTO;
import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;


public interface IEstadisticaService {
    ProvinciaDTO obtenerProvinciaConMasHechos(Long coleccionID);
    CategoriaDTO obtenerCategoriaConMasHechos();
    ProvinciaDTO obtenerProvinciaConMasHechosPorCategoria(String categoria);
    Integer obtenerHoraConMasHechosPorCategoria(String categoria);
}
