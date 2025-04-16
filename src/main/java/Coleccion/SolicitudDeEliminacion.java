package Coleccion;

import Usuario.Contribuyente;

public class SolicitudDeEliminacion {
    Hecho hecho;
    String descripcion;
    Contribuyente solicitante;
    boolean pendiente;


    public SolicitudDeEliminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.pendiente = true;
    }

    public void aceptarEliminacion(){
        hecho.eliminado = true;
    }
    public void rechazarEliminacion(){
        //TODO DELETEAR ESTA ENTIDAD (SELF DELETE)
    }
    public Hecho getHecho() {
        return hecho;
    }
}
