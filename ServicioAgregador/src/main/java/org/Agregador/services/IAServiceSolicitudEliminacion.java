package org.Agregador.services;

import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;

public interface IAServiceSolicitudEliminacion {
    public void recibirSolicitud(SolicitudInputDTO solicitudInputDTO);
    public void aceptarSolicitud(SolicitudInputDTO solicitudInputDTO);
    public void rechazarSolicitud(SolicitudInputDTO solicitudInputDTO);
}
