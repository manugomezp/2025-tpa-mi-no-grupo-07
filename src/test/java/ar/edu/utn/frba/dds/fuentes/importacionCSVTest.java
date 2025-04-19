package ar.edu.utn.frba.dds.fuentes;

import ar.edu.utn.frba.dds.Coleccion.TipoFuente;

import ar.edu.utn.frba.dds.Fuentes.AdapterImportadorCSV;
import ar.edu.utn.frba.dds.Fuentes.Fuente;
import ar.edu.utn.frba.dds.Usuario.Administrador;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class importacionCSVTest {


@Test
public void comoAdministradorPuedoImportarCsvAUnaFuente() {
    
    Administrador admin = new Administrador("Tralalero Tralalá","ttralala", "porKoaleroporKoala");

    // Crear una fuente de datos CSV
    Fuente fuenteCSV = new Fuente("Accidentes 2024", TipoFuente.ESTATICA, "F:/DdS/2025-tpa-mi-no-grupo-07/src/main/ArchivosFuentesEstaticas/desastres_sanitarios_contaminacion_argentina.csv");
    
    //Creo un objeto del importador para adjuntarlo a mi Fuente
    AdapterImportadorCSV adapterImportadorCSV = new AdapterImportadorCSV();
    fuenteCSV.setImportadorAdapter(adapterImportadorCSV);

    //Importo como Administrador el CSV a la fuente
    admin.importarCSV(fuenteCSV);
    
    // Verificar que los hechos se importaron correctamente
    Assertions.assertEquals(10000, fuenteCSV.getHechos().size());
}


}
