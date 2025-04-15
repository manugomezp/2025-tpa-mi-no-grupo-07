package Coleccion;

import Usuario.Contribuyente;

public class SolicitudDeElminacion {
    Hecho hecho;
    String descripcion;
    Contribuyente solicitante;
    boolean pendiente;


    public SolicitudDeElminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.pendiente = true;
    }

    public void aceptarEliminacion(Hecho hecho){
        hecho.eliminado = true;
    }

    public Hecho getHecho() {
        return hecho;
    }
}
