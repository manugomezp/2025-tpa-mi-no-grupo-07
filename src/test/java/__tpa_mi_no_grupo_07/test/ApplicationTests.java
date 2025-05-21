package __tpa_mi_no_grupo_07.test;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.*;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.*;
import __tpa_mi_no_grupo_07.services.impl.FuenteService;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testImportarHechosDesdeCSV() {
		// Arrange
		Fuente fuente = new Fuente("Test CSV", TipoFuente.ESTATICA, "src/main/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv");
		fuente.setImportadorAdapter(new AdapterImportadorCSV());
		FuenteService fuenteService = new FuenteService();

		// Act
		var hechos = fuenteService.importarHechosDeFuente(fuente);

		// Assert
		assertNotNull(hechos);
		assertFalse(hechos.isEmpty());
		assertEquals(TipoOrigen.CARGA_DATASET, hechos.get(0).getOrigen());
	}

	@Test
	void testImportarHechosDesdeProxy() {
		// Arrange
		Fuente fuente = new Fuente("Test Proxy", TipoFuente.PROXY);
		ImportadorProxyCatedra importadorProxy = new ImportadorProxyCatedra("https://api-ddsi.disilab.ar/public");
		fuente.setImportadorAdapter(new AdapterImportadorProxyCatedra(importadorProxy));
		FuenteService fuenteService = new FuenteService();

		// Act
		var hechos = fuenteService.importarHechosDeFuente(fuente);

		// Assert
		assertNotNull(hechos);
		assertFalse(hechos.isEmpty());
		assertEquals(TipoOrigen.CARGA_CONTRIBUYENTE, hechos.get(0).getOrigen());
	}

}
