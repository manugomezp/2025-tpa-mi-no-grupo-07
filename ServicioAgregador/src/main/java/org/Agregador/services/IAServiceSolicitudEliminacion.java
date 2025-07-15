package org.Agregador.services;

import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;

public interface IAServiceSolicitudEliminacion {
    void recibirSolicitud(SolicitudInputDTO solicitudInputDTO);
    void aceptarSolicitud(SolicitudInputDTO solicitudInputDTO);
    void rechazarSolicitud(SolicitudInputDTO solicitudInputDTO);
}
