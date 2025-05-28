package __tpa_mi_no_grupo_07.test;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.repository.ICategoriaRepository;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.models.repository.impl.CategoriaRepository;
import __tpa_mi_no_grupo_07.services.IHechoService;
import __tpa_mi_no_grupo_07.services.impl.HechoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.*;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.*;
import __tpa_mi_no_grupo_07.services.impl.FuenteService;

import java.time.LocalDateTime;
import java.util.List;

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

	@Autowired
	private HechoService hechoService;

	@Autowired
	private ICategoriaRepository categoriaRepository;

	@Autowired
	private IHechoRepository hechoRepository;

	@Test
	void testCrearHechoAPartirDeFuenteDinamica() {
		// Arrange
		Categoria categoria = new Categoria("Derrumbes urbanos");
		categoriaRepository.guardar(categoria);

		HechoInputDTO hechoInputDTO = new HechoInputDTO();
		hechoInputDTO.setLatitud(-34.609653935084694);
		hechoInputDTO.setLongitud(-58.392586274736125);
		hechoInputDTO.setCategoriaId(categoria.getId());
		hechoInputDTO.setFecha(LocalDateTime.now());
		hechoInputDTO.setTitulo("Derrumbe en Congreso de la Nación");
		hechoInputDTO.setDescripcion("Derrumbe en Congreso");

		// Act
		hechoService.subirHecho(hechoInputDTO);

		// Assert
		List<Hecho> hechosGuardados = hechoRepository.buscarATodos();
		assertFalse(hechosGuardados.isEmpty());

		Hecho hecho = hechosGuardados.get(hechosGuardados.size() - 1); // tomamos el último guardado
		assertEquals("Derrumbe en Congreso de la Nación", hecho.getTitulo());
		assertEquals("Derrumbe en Congreso", hecho.getDescripcion());
		assertEquals(-34.609653935084694, hecho.getUbicacion().getLatitud());
		assertEquals(-58.392586274736125, hecho.getUbicacion().getLongitud());
		assertEquals(categoria.getId(), hecho.getCategoria().getId());
		assertEquals(TipoOrigen.CARGA_CONTRIBUYENTE, hecho.getOrigen());
		assertEquals(TipoFuente.DINAMICA, hecho.getFuente().getTipo());
	}
}
