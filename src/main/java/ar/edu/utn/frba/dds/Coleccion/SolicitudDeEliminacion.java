package ar.edu.utn.frba.dds.Coleccion;

import ar.edu.utn.frba.dds.Usuario.Contribuyente;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudDeEliminacion {

    private Hecho hecho;
    private String descripcion;
    private Contribuyente solicitante;
    private Boolean pendiente;
    private Boolean estado;

    public SolicitudDeEliminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        if (descripcion.length() >= 500 ){
            this.descripcion = descripcion;
        }else {
            throw new IllegalArgumentException("La descripción debe tener al menos 500 caracteres.");
        }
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
