package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Usuario;


import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;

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
