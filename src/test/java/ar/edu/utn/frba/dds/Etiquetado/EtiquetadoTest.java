package ar.edu.utn.frba.dds.Etiquetado;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import ar.edu.utn.frba.dds.Coleccion.TipoOrigen;
import ar.edu.utn.frba.dds.Coleccion.Ubicacion;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

public class EtiquetadoTest {
    Hecho caidaAvionOlavarria = new Hecho("Caída de aeronave impacta en Olavarría",
            "Descripción caída de Aeronave en Olavarria.",
            "Caída de Aeronave",
            new Ubicacion(-36.868375, -60.343297),
            TipoOrigen.CARGA_MANUAL,
            LocalDate.of(2001, 11, 29)
    );

    @Test
    public void testEtiquetado(){

        caidaAvionOlavarria.setEtiqueta(List.of("Olavarria","Grave"));
        Assertions.assertEquals(2, caidaAvionOlavarria.getEtiqueta().size());

    }
}
