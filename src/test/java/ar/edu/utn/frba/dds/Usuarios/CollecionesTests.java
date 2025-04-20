package ar.edu.utn.frba.dds.Usuarios;

import ar.edu.utn.frba.dds.Coleccion.*;
import ar.edu.utn.frba.dds.Fuentes.Fuente;
import ar.edu.utn.frba.dds.Usuario.Administrador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class CollecionesTests {
    Hecho caidaAvionOlavarria = new Hecho("Caída de aeronave impacta en Olavarría",
            "Descripción caída de Aeronave en Olavarria.",
            "Caída de Aeronave",
            new Ubicacion(-36.868375, -60.343297),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2001, 11, 29)
    );
    Hecho accidenteMaqIndustrial = new Hecho("Serio incidente: Accidente con maquinaria industrial en Chos Malal, Neuquén",
            "Descripción accidente máquina industrial en Neuquén.",
            "Accidente con maquinaria industrial",
            new Ubicacion(-37.345571, -70.241485),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2001, 8, 16)
    );
    Hecho caidaAvionStaFe = new Hecho("Caída de aeronave impacta en Venado Tuerto, Santa Fe",
            "Descripción caída de Aeronave en Santa Fé.",
            "Caída de Aeronave",
            new Ubicacion(-33.768051, -61.921032),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2008, 8, 8)
    );
    Hecho accidenteEnPasoANivel = new Hecho("Accidente en paso a nivel deja múltiples daños en Pehuajó, Buenos Aires",
            "Descripción de accidente en paso a nivel en Pehuajó.",
            "Accidente en paso a nivel",
            new Ubicacion(-35.855811, -61.940589),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2020, 1, 27)
    );
    Hecho derrumbeEnRoqueSPenia = new Hecho("Devastador Derrumbe en obra en construcción afecta a Presidencia Roque Sáenz Peña",
            "Grave caída de aeronave ocurrió en las inmediaciones de Olavarría, Buenos Aires. El incidente provocó pánico entre los residentes locales. Voluntarios de diversas organizaciones se han sumado a las tareas de auxilio.",
            "Derrumbe en obra en construcción",
            new Ubicacion(-26.780008, -60.458782),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2016, 6, 4)
    );

    @Test
    public void testAdminCreaColeccion() {

        
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                "Accidentes automovilisticos",gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDate.now());
        Fuente unaFuente = new Fuente("Dummy", TipoFuente.ESTATICA, "dummy/dummy.csv");
        Administrador admin = new Administrador("Mark Scott", "lumonMrScott","iMissMrC4s3y");
        // TODO OBTENER LOS HECHOS (VARIOS) A PARTIR DE LA COLECCIÓN
        
        
        
        Coleccion accidentesLaMatanza;
        accidentesLaMatanza = admin.crearColeccion("Accidentes automovilisticos LMTZA","Accidentes automovilisticos en La Matanza",unaFuente);
        accidentesLaMatanza.getHechos().add(hecho);
        Assertions.assertNotNull(accidentesLaMatanza);
        Assertions.assertEquals(1, accidentesLaMatanza.getHechos().size());
    }
}
