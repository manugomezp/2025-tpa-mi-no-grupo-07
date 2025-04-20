package ar.edu.utn.frba.dds.Usuarios;
import ar.edu.utn.frba.dds.Coleccion.Hecho;
import ar.edu.utn.frba.dds.Coleccion.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.Coleccion.TipoOrigen;
import ar.edu.utn.frba.dds.Coleccion.Ubicacion;
import ar.edu.utn.frba.dds.Usuario.Administrador;
import ar.edu.utn.frba.dds.Usuario.Contribuyente;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;


public class SolicitudesEliminacionTests {

    // TODO UTILIZAR LOS HECHOS DEL DOC

    @Test
    public void testRealizarSolicitudDeEliminacion() {
        Contribuyente contribuyente = new Contribuyente("Al Simmons");
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDate.now());
        SolicitudDeEliminacion solicitud = contribuyente.solicitarEliminacion(hecho,"Este hecho no es reelevante para el sistema");

        Assertions.assertTrue(solicitud.getPendiente());
    }
    @Test
    public void testAceptarSolicitudDeEliminacion() {
        Contribuyente contribuyente = new Contribuyente("Al Simmons");
        Administrador admin = new Administrador("Mark Scott", "lumonMrScott","iMissMrC4s3y");
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDate.now());
        SolicitudDeEliminacion solicitud = contribuyente.solicitarEliminacion(hecho,"Este hecho no es reelevante para el sistema");
        admin.aceptarSolicitud(solicitud);
        Assertions.assertTrue(hecho.getEliminado());
    }
    @Test
    public void testRechazarSolicitudDeEliminacion() {
        Contribuyente contribuyente = new Contribuyente("Al Simmons");
        Administrador admin = new Administrador("Mark Scott", "lumonMrScott","iMissMrC4s3y");
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDate.now());
        SolicitudDeEliminacion solicitud = contribuyente.solicitarEliminacion(hecho,"Este hecho no es reelevante para el sistema");
        admin.rechazarSolicitudEliminarHecho(solicitud);
        Assertions.assertNull(hecho.getEliminado());
        //Assertions.assertNull(solicitud);  //TODO ver como hacemos para "eliminar" la solicitud
    }
}
