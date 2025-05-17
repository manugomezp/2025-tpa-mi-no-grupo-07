package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Fuentes;

import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Fuentes.AdapterImportadorCSV;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Usuario.Administrador;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class ImportacionCSVTest {


@Test
public void comoAdministradorPuedoImportarCsvAUnaFuente() {
    
   // Administrador admin = new Administrador("Tralalero Tralalá","ttralala", "porKoaleroporKoala");
    String rutaArchivo = "src/main/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv";
    Fuente fuenteCSV = new Fuente("Accidentes 2024", TipoFuente.ESTATICA, rutaArchivo);
    AdapterImportadorCSV adapterImportadorCSV = new AdapterImportadorCSV();
    fuenteCSV.setImportadorAdapter(adapterImportadorCSV);

    // Act
    fuenteCSV.importarFuenteCSV();
    
    // Assert
    Assertions.assertNotNull(fuenteCSV.getHechos(), "La lista de hechos no debería ser null");
    Assertions.assertFalse(fuenteCSV.getHechos().isEmpty(), "La lista de hechos no debería estar vacía");
    Assertions.assertEquals(15000, fuenteCSV.getHechos().size(), "La cantidad de hechos importados no coincide con lo esperado");
    }


}
