package Usuario;

import Coleccion.Coleccion;
import Coleccion.Hecho;
import java.util.List;
import Coleccion.SolicitudDeElminacion;

public class   Administrador {
    String nombre;
    String usuario;
    String contrasenia;

    public Administrador(String nombre, String usuario, String contrasenia) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
    }

    private Coleccion crearColeccion(String titulo, String descripcion) {
        return new Coleccion(titulo, descripcion);
    }

    private void rechazarSolicitudEliminarHecho(SolicitudDeElminacion solicitudDeElminacion) {
        // Borrar solicitud de eliminacion(?)
        solicitudDeElminacion = null;

    }

    private void aceptarSolicitud(SolicitudDeElminacion solicitudDeElminacion) {
        solicitudDeElminacion.aceptarEliminacion(solicitudDeElminacion.getHecho());

    }
}
