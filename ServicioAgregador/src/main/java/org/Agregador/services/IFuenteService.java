package org.Agregador.services;

import org.Agregador.models.dtos.input.RutaFuenteDTO;
import org.Agregador.models.entities.Coleccion.Fuente;

import java.util.List;

public interface IFuenteService {
    void enviarFuentes(List<RutaFuenteDTO> rutas);
    void cargarFuentes(List<RutaFuenteDTO> rutas);
}
