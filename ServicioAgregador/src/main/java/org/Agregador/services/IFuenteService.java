package org.Agregador.services;

import org.Agregador.models.dtos.input.RutaFuenteDTO;
import org.Agregador.models.entities.Coleccion.Fuente;

import java.util.List;

public interface IFuenteService {
    void enviarFuentes();
    void cargarFuentes(List<RutaFuenteDTO> rutas);
}
