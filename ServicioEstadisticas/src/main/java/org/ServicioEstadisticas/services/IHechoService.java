package org.ServicioEstadisticas.services;

import org.ServicioEstadisticas.models.dtos.input.ColeccionInputDTO;

import java.util.List;

public interface IHechoService {
    void procesar_hechos(List<ColeccionInputDTO> colecciones);
    void generar_hechos(List<ColeccionInputDTO> colecciones);

}
