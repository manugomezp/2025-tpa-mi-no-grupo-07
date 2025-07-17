package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.Agregador.models.repository.ISolicitudEliminacionRepository;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AServiceSolicitudEliminacion implements IAServiceSolicitudEliminacion {

    @Autowired
    public ISolicitudEliminacionRepository solicitudEliminacionRepository;
    //TODO Hacer repositorios de usuarios e inyectarlos aca



    @Override
    public void recibirSolicitud(SolicitudInputDTO solicitudInputDTO){
        //CONVERTIR INPUTDTO A SOLICITUD Y GUADARLA
        //A Q ADMIN SE LA ASIGNO???
    }
    @Override
    public void aceptarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion){
        //ACEPTAR????????
    }
    @Override
    public void rechazarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion){
        //RECHAZAR????????
    }
}
