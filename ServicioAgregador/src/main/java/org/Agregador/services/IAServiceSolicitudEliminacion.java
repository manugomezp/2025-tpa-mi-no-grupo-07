package org.Agregador.services;

import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;

public interface IAServiceSolicitudEliminacion {
    public void recibirSolicitud(SolicitudInputDTO solicitudInputDTO);
    public void aceptarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion);
    public void rechazarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion);
}
