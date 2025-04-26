package ar.edu.utn.frba.dds.SolicitudDeEliminacion;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import ar.edu.utn.frba.dds.Usuario.Contribuyente;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudDeEliminacion {

    private Hecho hecho;
    private String descripcion;
    private Contribuyente solicitante;
    private Estado estado = new Estado();

    public SolicitudDeEliminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        if (descripcion.length() >= 500 ){
            this.descripcion = descripcion;
        }else {
            throw new IllegalArgumentException("La descripción debe tener al menos 500 caracteres.");
        }
        this.solicitante = solicitante;

        estado.setEstadoActual(TipoEstado.PENDIENTE);
    }

    public void aceptarEliminacion(){
        hecho.setEliminado(true);
        estado.setEstadoActual(TipoEstado.ACEPTADO);
    }
    public void rechazarEliminacion(){
        estado.setEstadoActual(TipoEstado.RECHAZADO);
    }

    public TipoEstado getEstadoActual(){return estado.estadoActual;}
}
