package Usuario;

import Coleccion.Coleccion;
import Coleccion.Hecho;
import java.util.List;
import Coleccion.SolicitudDeEliminacion;

public class   Administrador {
    String nombreCompleto;
    String usuario;
    String contrasenia;

    public Administrador(String nombreCompleto, String usuario, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
    }

    private Coleccion crearColeccion(String titulo, String descripcion) {
        return new Coleccion(titulo, descripcion);
    }

    private void rechazarSolicitudEliminarHecho(SolicitudDeEliminacion solicitudDeElminacion) {
        // Borrar solicitud de eliminacion(?)
        solicitudDeElminacion = null;
    }

    private void aceptarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion) {
        solicitudDeEliminacion.aceptarEliminacion();

    }
}
