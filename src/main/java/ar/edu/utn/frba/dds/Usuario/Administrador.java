package ar.edu.utn.frba.dds.Usuario;

import ar.edu.utn.frba.dds.Coleccion.Coleccion;
import ar.edu.utn.frba.dds.CriteriosPertenencia.*;
import ar.edu.utn.frba.dds.Coleccion.Hecho;
import java.util.List;
import ar.edu.utn.frba.dds.Fuentes.Fuente;
import ar.edu.utn.frba.dds.Coleccion.SolicitudDeEliminacion;

public class Administrador {
    private String nombreCompleto;
    private String usuario;
    private String contrasenia;

    public Administrador(String nombreCompleto, String usuario, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
    }

    public Coleccion crearColeccion(String titulo, String descripcion) {
        return new Coleccion(titulo, descripcion);
        //TODO fijarse si le debemos pasar algo más, o hacer otra cosa
        //Criterio de pertenencia etc etc
    }

    public void aceptarSolicitud(SolicitudDeEliminacion solicitudDeEliminacion) {
        solicitudDeEliminacion.aceptarEliminacion();

    }


    public void rechazarSolicitudEliminarHecho(SolicitudDeEliminacion solicitudDeElminacion) {
        // Borrar solicitud de eliminacion
        //ESTO NO NULLEA EL OBJETO!!!!!!!!!!!
        solicitudDeElminacion = null;
    }

    public void importarCSV(Fuente fuente){
        fuente.importarFuenteCSV();
    }
}
