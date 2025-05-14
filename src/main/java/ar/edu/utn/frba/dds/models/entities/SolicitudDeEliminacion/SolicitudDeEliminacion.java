package ar.edu.utn.frba.dds.models.entities.SolicitudDeEliminacion;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.entities.Usuario.Administrador;
import ar.edu.utn.frba.dds.models.entities.Usuario.Contribuyente;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudDeEliminacion {

    private Hecho hecho;
    private String descripcion;
    private Contribuyente solicitante;
    private Administrador adminEncargado;
    private Estado estado;

    public SolicitudDeEliminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        if (descripcion.length() >= 500 ){
            this.descripcion = descripcion;
        }else {
            throw new IllegalArgumentException("La descripción debe tener al menos 500 caracteres.");
        }
        this.solicitante = solicitante;
        this.estado = new Estado();
        estado.setEstadoActual(estado.getEstadoActual());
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
