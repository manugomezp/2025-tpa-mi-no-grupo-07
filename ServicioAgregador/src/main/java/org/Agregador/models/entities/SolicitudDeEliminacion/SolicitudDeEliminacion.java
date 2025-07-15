package org.Agregador.models.entities.SolicitudDeEliminacion;

import org.Agregador.models.entities.Usuario.Administrador;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SolicitudDeEliminacion {

    private Long id;
    private Long hecho_id;
    private String descripcion;
    private String solicitante;
    private Administrador adminEncargado;
    private TipoEstado estado;
    //Historial cambios de estado
    private TrazabilidadSolicitud trazabilidadSolicitud;

    public SolicitudDeEliminacion(Long id, String descripcion, String solicitante) {
        this.hecho_id = id;
        if (descripcion.length() >= 500 ){
            this.descripcion = descripcion;
        }else {
            throw new IllegalArgumentException("La descripción debe tener al menos 500 caracteres.");
        }
        this.solicitante = solicitante;
        //estado.setEstadoActual(estado.getEstadoActual());
        this.cambiarEstado(TipoEstado.PENDIENTE);
        this.trazabilidadSolicitud = new TrazabilidadSolicitud();
    }


    public TipoEstado getEstadoActual(){return estado;}

    public void cambiarEstado(TipoEstado estadoNuevo) {
        if (estadoNuevo == null) {
            throw new IllegalArgumentException("El nuevo estado no puede ser null");
        }
        if (this.estado == estadoNuevo) {
            return; // ya está en ese estado, no hace nada
        }
        this.estado = estadoNuevo;
        this.trazabilidadSolicitud.agregarEstado(estadoNuevo, LocalDateTime.now());
    }
}