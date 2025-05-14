package ar.edu.utn.frba.dds.CriteriosDePertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.*;
import ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia.CriterioCategoria;
import ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia.CriterioCompuesto;
import ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia.CriterioFecha;
import ar.edu.utn.frba.dds.models.entities.Fuentes.Fuente;
import ar.edu.utn.frba.dds.models.entities.Fuentes.ImportadorFuente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CriterioDePertenenciaTest {

    Categoria caidaAeronave = new Categoria("Caída de Aeronave");
    Categoria accidenteMaquinariaIndustrial = new Categoria("");
    Categoria accidenteEnPasoANivel = new Categoria("");
    Categoria derrumbeObraEnConstruccion = new Categoria("");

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
            "Descripción de derrumbe en obra.",
            derrumbeObraEnConstruccion,
            new Ubicacion(-26.780008, -60.458782),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2016, 6, 4)
    );

    List<Hecho> listaDeHechos;
    Fuente unaFuente;
    Coleccion laColeccion;

    @BeforeEach
    void setUp() {
        // Armo la lista de hechos
        listaDeHechos = new ArrayList<>();
        listaDeHechos.add(caidaAvionStaFe);
        listaDeHechos.add(derrumbeEnRoqueSPenia);
        listaDeHechos.add(accPasoNivelPehuajo);
        listaDeHechos.add(caidaAvionOlavarria);
        listaDeHechos.add(accidenteMaqIndustrial);

        // Creo el mock del importador
        ImportadorFuente importadorMock = Mockito.mock(ImportadorFuente.class);
        when(importadorMock.importarCSV(any(Fuente.class))).thenReturn(listaDeHechos);

        // Asigno la fuente con el mock
        unaFuente = new Fuente("Dummy", TipoFuente.ESTATICA, "dummy/dummy.csv");
        unaFuente.setImportadorAdapter(importadorMock);

        // Creo la colección
        this.laColeccion = new Coleccion("Hechos 2000/10", "Aquí se encuentran los hechos de la decada 2000/10", unaFuente);
    }

    @Test
    public void testCriterioFecha() {
        CriterioFecha criterioFecha = new CriterioFecha(LocalDate.of(2000, 1, 1), LocalDate.of(2010, 1, 1));
        laColeccion.setCriterioDePertenencia(criterioFecha);
        laColeccion.agregarHechos();

        assertNotNull(laColeccion);
        assertEquals(3, laColeccion.getHechos().size());
    }

    @Test
    public void testCriterioCompuesto() {
        CriterioFecha criterioFecha = new CriterioFecha(LocalDate.of(2000, 1, 1), LocalDate.of(2010, 1, 1));
        CriterioCategoria criterioCategoria = new CriterioCategoria(caidaAeronave);
        CriterioCompuesto criterioCompuesto = new CriterioCompuesto();
        criterioCompuesto.addCriterio(criterioFecha);
        criterioCompuesto.addCriterio(criterioCategoria);

        laColeccion.setCriterioDePertenencia(criterioCompuesto);
        laColeccion.agregarHechos();

        assertNotNull(laColeccion);
        assertEquals(2, laColeccion.getHechos().size());
    }
}

