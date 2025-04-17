package ar.edu.utn.frba.dds.personas;
import Coleccion.Hecho;
import Coleccion.SolicitudDeEliminacion;
import Coleccion.TipoOrigen;
import Coleccion.Ubicacion;
import Usuario.Administrador;
import Usuario.Contribuyente;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;


public class solicitudesEliminacionTests {



    @Test
    public void testRealizarSolicitudDeEliminacion() {
        Contribuyente contribuyente = new Contribuyente("Al Simmons");
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDateTime.now());
        SolicitudDeEliminacion solicitud = contribuyente.solicitarEliminacion(hecho,"Este hecho no es reelevante para el sistema");

        Assertions.assertTrue(solicitud.isPendiente());
    }
    @Test
    public void testAceptarSolicitudDeEliminacion() {
        Contribuyente contribuyente = new Contribuyente("Al Simmons");
        Administrador admin = new Administrador("Mark Scott", "lumonMrScott","iMissMrC4s3y");
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDateTime.now());
        SolicitudDeEliminacion solicitud = contribuyente.solicitarEliminacion(hecho,"Este hecho no es reelevante para el sistema");
        admin.aceptarSolicitud(solicitud);
        Assertions.assertTrue(hecho.isEliminado());
    }
    @Test
    public void testRechazarSolicitudDeEliminacion() {
        Contribuyente contribuyente = new Contribuyente("Al Simmons");
        Administrador admin = new Administrador("Mark Scott", "lumonMrScott","iMissMrC4s3y");
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDateTime.now());
        SolicitudDeEliminacion solicitud = contribuyente.solicitarEliminacion(hecho,"Este hecho no es reelevante para el sistema");
        admin.rechazarSolicitudEliminarHecho(solicitud);
        Assertions.assertFalse(hecho.isEliminado());
        //Assertions.assertNull(solicitud);  //TODO ver como hacemos para "eliminar" la solicitud
    }
}
