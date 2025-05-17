package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Usuarios;

import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Coleccion.*;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class CollecionesTests {

    Categoria caidaAeronave = new Categoria("Caída de Aeronave");
    Categoria accidenteMaquinariaIndustrial = new Categoria("");
    Categoria accidenteEnPasoANivel = new Categoria("");
    Categoria derrumbeObraEnConstruccion = new Categoria("");
    Categoria accidenteAutomovilistico = new Categoria("");
    Hecho caidaAvionOlavarria = new Hecho("Caída de aeronave impacta en Olavarría",
            "Descripción caída de Aeronave en Olavarria.",
            caidaAeronave,
            new Ubicacion(-36.868375, -60.343297),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2001, 11, 29)
    );
    Hecho accidenteMaqIndustrial = new Hecho("Serio incidente: Accidente con maquinaria industrial en Chos Malal, Neuquén",
            "Descripción accidente máquina industrial en Neuquén.",
            accidenteMaquinariaIndustrial,
            new Ubicacion(-37.345571, -70.241485),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2001, 8, 16)
    );
    Hecho caidaAvionStaFe = new Hecho("Caída de aeronave impacta en Venado Tuerto, Santa Fe",
            "Descripción caída de Aeronave en Santa Fé.",
            caidaAeronave,
            new Ubicacion(-33.768051, -61.921032),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2008, 8, 8)
    );
    Hecho accPasoNivelPehuajo = new Hecho("Accidente en paso a nivel deja múltiples daños en Pehuajó, Buenos Aires",
            "Descripción de accidente en paso a nivel en Pehuajó.",
            accidenteEnPasoANivel ,
            new Ubicacion(-35.855811, -61.940589),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2020, 1, 27)
    );
    Hecho derrumbeEnRoqueSPenia = new Hecho("Devastador Derrumbe en obra en construcción afecta a Presidencia Roque Sáenz Peña",
            "Grave caída de aeronave ocurrió en las inmediaciones de Olavarría, Buenos Aires. El incidente provocó pánico entre los residentes locales. Voluntarios de diversas organizaciones se han sumado a las tareas de auxilio.",
            derrumbeObraEnConstruccion,
            new Ubicacion(-26.780008, -60.458782),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2016, 6, 4)
    );

    @Test
    public void testAdminCreaColeccion() {

        
        Ubicacion gralPazAlturaMadero = new Ubicacion(-34.682621, -58.491059);
        Hecho hecho = new Hecho("Choque en Gral Paz","Choque de un camion con un utilitario a la altura de Madero",
                accidenteAutomovilistico,gralPazAlturaMadero, TipoOrigen.CARGA_DATASET, LocalDate.now());
        Fuente unaFuente = new Fuente("Dummy", TipoFuente.ESTATICA, "dummy/dummy.csv");


        Coleccion coleccionPrueba = new Coleccion("Coleccion Prueba", "", unaFuente);
        //Agregamos los hechos por defecto, además del dummy creado por nosotros
        coleccionPrueba.getHechos().add(hecho);
        coleccionPrueba.getHechos().add(caidaAvionOlavarria);
        coleccionPrueba.getHechos().add(accidenteMaqIndustrial);
        coleccionPrueba.getHechos().add(caidaAvionStaFe);
        coleccionPrueba.getHechos().add(accPasoNivelPehuajo);
        coleccionPrueba.getHechos().add(derrumbeEnRoqueSPenia);
        //En total son 6
        Assertions.assertNotNull(coleccionPrueba);
        Assertions.assertEquals(6, coleccionPrueba.getHechos().size());
    }
}
