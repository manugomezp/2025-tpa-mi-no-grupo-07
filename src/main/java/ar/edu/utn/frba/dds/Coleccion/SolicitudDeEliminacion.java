package ar.edu.utn.frba.dds.Coleccion;

import ar.edu.utn.frba.dds.Usuario.Contribuyente;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudDeEliminacion {
    // TODO VALIDACIÓN DE AL MENOS 500 CARACTERES
    // TODO ATRIBUTO ESTADO PARA LA SOLICITUD

    private Hecho hecho;
    private String descripcion;
    private Contribuyente solicitante;
    private Boolean pendiente;
    private Boolean estado;

    public SolicitudDeEliminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.pendiente = true;
    }

    public void aceptarEliminacion(){
        hecho.setEliminado(true);
        this.setEstado(true);
        this.setPendiente(false);
    }
    public void rechazarEliminacion(){
        this.setEstado(false);
        this.setPendiente(false);
    }
}
