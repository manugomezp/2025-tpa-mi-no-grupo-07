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
    private boolean pendiente;

    //NO SE XQ NO ME TOMA EL GETTER, TUVE QUE HACER ESTO
    public boolean isPendiente() {
        return pendiente;
    }
    ///////////////////////////////////////////

    public SolicitudDeEliminacion(Hecho hecho, String descripcion, Contribuyente solicitante) {
        this.hecho = hecho;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.pendiente = true;
    }

    public void aceptarEliminacion(){
        hecho.setEliminado(true);
    }
    public void rechazarEliminacion(){
        //TODO DELETEAR ESTA ENTIDAD (SELF DELETE)
    }
    public Hecho getHecho() {
        return hecho;
    }
}
