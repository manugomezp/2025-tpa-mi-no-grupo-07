package ar.edu.utn.frba.dds.Fuentes;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.entities.Coleccion.TipoFuente;

import ar.edu.utn.frba.dds.models.entities.Fuentes.AdapterImportadorCSV;
import ar.edu.utn.frba.dds.models.entities.Fuentes.Fuente;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;


public class ImportacionCSVTest {


@Test
public void comoAdministradorPuedoImportarCsvAUnaFuente() {
    
   // Administrador admin = new Administrador("Tralalero Tralalá","ttralala", "porKoaleroporKoala");
    String rutaArchivo = "src/main/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv";
    Fuente fuenteCSV = new Fuente("Accidentes 2024", TipoFuente.ESTATICA, rutaArchivo);
    AdapterImportadorCSV adapterImportadorCSV = new AdapterImportadorCSV();
    fuenteCSV.setImportadorAdapter(adapterImportadorCSV);

    List<Hecho> hechosImportados = fuenteCSV.importarHechos();
    // Assert
    Assertions.assertNotNull(hechosImportados, "La lista de hechos no debería ser null");
    Assertions.assertFalse(hechosImportados.isEmpty(), "La lista de hechos no debería estar vacía");
    Assertions.assertEquals(15000, hechosImportados.size(), "La cantidad de hechos importados no coincide con lo esperado");
    }


}
