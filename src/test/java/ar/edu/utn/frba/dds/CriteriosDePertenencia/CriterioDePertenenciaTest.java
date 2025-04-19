package ar.edu.utn.frba.dds.CriteriosDePertenencia;

import ar.edu.utn.frba.dds.Coleccion.Coleccion;
import ar.edu.utn.frba.dds.CriteriosPertenencia.*;
import ar.edu.utn.frba.dds.Coleccion.Hecho;
import ar.edu.utn.frba.dds.Coleccion.TipoOrigen;
import ar.edu.utn.frba.dds.Coleccion.Ubicacion;
import ar.edu.utn.frba.dds.Usuario.Administrador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CriterioDePertenenciaTest {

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
    public void testCriterioFecha() {

        CriterioFecha criterioFecha = new CriterioFecha(LocalDate.of(2000, 1, 1), LocalDate.of(2010, 1, 1));
        Administrador unAdmin = new Administrador("Malcom Braida", "kakoSL21", "abcde");
        Coleccion laColeccion = unAdmin.crearColeccion("Hechos 2000/10", "Aquí se encuentran los hechos de la decada 2000/10");
        laColeccion.setCriterioDePertenencia(criterioFecha);

        List<Hecho> listaDeHechos = new ArrayList<>();
        listaDeHechos.add(caidaAvionStaFe);
        listaDeHechos.add(derrumbeEnRoqueSPenia);
        listaDeHechos.add(accidenteEnPasoANivel);
        listaDeHechos.add(caidaAvionOlavarria);
        listaDeHechos.add(accidenteMaqIndustrial);

        laColeccion.agregarHechos(listaDeHechos);

        Assertions.assertNotNull(laColeccion);
        Assertions.assertEquals(3, laColeccion.getHechos().size());

//        List<Hecho> listaFiltrada = new ArrayList<>();
//        listaFiltrada.add(caidaAvionOlavarria);
//        listaFiltrada.add(caidaAvionStaFe);
//        listaFiltrada.add(accidenteMaqIndustrial);
//
//        Assertions.assertArrayEquals(listaFiltrada, laColeccion.getHechos());

    }

    @Test
    public void testCriterioCompuesto() {

        CriterioFecha criterioFecha = new CriterioFecha(LocalDate.of(2000, 1, 1), LocalDate.of(2010, 1, 1));
        CriterioCategoria criterioCategoria = new CriterioCategoria("Caída de Aeronave");
        CriterioCompuesto criterioCompuesto = new CriterioCompuesto();
        criterioCompuesto.addCriterio(criterioFecha);
        criterioCompuesto.addCriterio(criterioCategoria);

        Administrador unAdmin = new Administrador("Malcom Braida", "kakoSL21", "abcde");
        Coleccion laColeccion = unAdmin.crearColeccion("Hechos 2000/10", "Aquí se encuentran los hechos de la decada 2000/10");
        laColeccion.setCriterioDePertenencia(criterioCompuesto);

        List<Hecho> listaDeHechos = new ArrayList<>();
        listaDeHechos.add(caidaAvionStaFe);
        listaDeHechos.add(derrumbeEnRoqueSPenia);
        listaDeHechos.add(accidenteEnPasoANivel);
        listaDeHechos.add(caidaAvionOlavarria);
        listaDeHechos.add(accidenteMaqIndustrial);

        laColeccion.agregarHechos(listaDeHechos);

        Assertions.assertNotNull(laColeccion);
        Assertions.assertEquals(2, laColeccion.getHechos().size());

    }


}
