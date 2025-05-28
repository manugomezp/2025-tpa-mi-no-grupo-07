package __tpa_mi_no_grupo_07.test.Fuentes;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.AdapterImportadorCSV;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.AdapterImportadorProxyCatedra;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.ImportadorProxyCatedra;
import __tpa_mi_no_grupo_07.services.impl.FuenteService;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ImportacionTest {

    @Test
    public void comoAdministradorPuedoImportarCsvAUnaFuente() {
        // Administrador admin = new Administrador("Tralalero Tralalá","ttralala", "porKoaleroporKoala");
        String rutaArchivo = "src/main/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv";
        Fuente fuenteCSV = new Fuente("Accidentes 2024", TipoFuente.ESTATICA, rutaArchivo);
        FuenteService fuenteService = new FuenteService();
        AdapterImportadorCSV adapterImportadorCSV = new AdapterImportadorCSV();
        fuenteCSV.setImportadorAdapter(adapterImportadorCSV);

        // Act
        List<Hecho> resultado = fuenteService.importarHechosDeFuente(fuenteCSV);
        
        // Assert
        Assertions.assertNotNull(resultado, "La lista de hechos no debería ser null");
        Assertions.assertFalse(resultado.isEmpty(), "La lista de hechos no debería estar vacía");
        Assertions.assertEquals(15000, resultado.size(), "La cantidad de hechos importados no coincide con lo esperado");
    }

    @Test
    public void comoAdministradorPuedoImportarUnaFuenteProxy() {
        Fuente fuenteProxy = new Fuente("Accidentes 2024", TipoFuente.PROXY, null);
        FuenteService fuenteService = new FuenteService();
        AdapterImportadorProxyCatedra adapterImportadorProxy = new AdapterImportadorProxyCatedra(new ImportadorProxyCatedra("https://api-ddsi.disilab.ar/public"));
        fuenteProxy.setImportadorAdapter(adapterImportadorProxy);

        // Act
        List<Hecho> resultado = fuenteService.importarHechosDeFuente(fuenteProxy);
        
        // Assert
        Assertions.assertNotNull(resultado, "La lista de hechos no debería ser null");
        Assertions.assertFalse(resultado.isEmpty(), "La lista de hechos no debería estar vacía");
        Assertions.assertEquals(10, resultado.size(), "La cantidad de hechos importados no coincide con lo esperado");
    }


    
}
