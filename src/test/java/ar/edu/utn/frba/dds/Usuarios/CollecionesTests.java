package ar.edu.utn.frba.dds.Usuarios;

import ar.edu.utn.frba.dds.Coleccion.*;
import ar.edu.utn.frba.dds.Fuentes.Fuente;
import ar.edu.utn.frba.dds.Usuario.Administrador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class CollecionesTests {


    @Test
    public void testAdminCreaColeccion() {
        
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDate.now());
        Fuente unaFuente = new Fuente("Dummy", TipoFuente.ESTATICA, "dummy/dummy.csv");
        Administrador admin = new Administrador("Mark Scott", "lumonMrScott","iMissMrC4s3y");
        
        
        
        Coleccion accidentesLaMatanza;
        accidentesLaMatanza = admin.crearColeccion("Accidentes automovilisticos LMTZA","Accidentes automovilisticos en La Matanza",unaFuente);
        accidentesLaMatanza.getHechos().add(hecho);
        Assertions.assertNotNull(accidentesLaMatanza);
        Assertions.assertEquals(1, accidentesLaMatanza.getHechos().size());
    }
}
