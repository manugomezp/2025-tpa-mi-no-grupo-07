<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Usuario/Administrador.java
package ar.edu.utn.frba.dds.models.entities.Usuario;
import ar.edu.utn.frba.dds.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
========
package __tpa_mi_no_grupo_07.models.entities.Usuario;


import __tpa_mi_no_grupo_07.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Usuario/Administrador.java

public class Administrador {
    private String nombreCompleto;
    private Usuario usuario;

    public Administrador(String nombreCompleto, Usuario usuario) {
        this.nombreCompleto = nombreCompleto;
        this.usuario = usuario;
    }

    public void aceptarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion) {
        solicitudDeEliminacion.aceptarEliminacion();

    }


    public void rechazarSolicitudEliminarHecho(SolicitudDeEliminacion solicitudDeElminacion) {
        // Borrar solicitud de eliminacion
        //ESTO NO NULLEA EL OBJETO!!!!!!!!!!!
        solicitudDeElminacion = null;
    }
}
