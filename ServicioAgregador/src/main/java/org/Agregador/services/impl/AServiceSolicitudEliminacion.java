package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.repository.ISolicitudEliminacionRepository;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.springframework.beans.factory.annotation.Autowired;

public class AServiceSolicitudEliminacion implements IAServiceSolicitudEliminacion {

    @Autowired
    public ISolicitudEliminacionRepository solicitudEliminacionRepository;
    //TODO Hacer repositorios de usuarios e inyectarlos aca


    
    @Override
    void recibirSolicitud(SolicitudInputDTO solicitudInputDTO);
    @Override
    void aceptarSolicitud(SolicitudInputDTO solicitudInputDTO);
    @Override
    void rechazarSolicitud(SolicitudInputDTO solicitudInputDTO);
}
