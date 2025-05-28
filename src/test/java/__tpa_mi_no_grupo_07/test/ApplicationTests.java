package __tpa_mi_no_grupo_07.test;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioCategoria;
import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import __tpa_mi_no_grupo_07.models.repository.ICategoriaRepository;
import __tpa_mi_no_grupo_07.models.repository.IColeccionesRepository;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.services.IAgregadorService;
import __tpa_mi_no_grupo_07.services.impl.HechoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.*;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.*;
import __tpa_mi_no_grupo_07.services.impl.FuenteService;
import java.util.concurrent.atomic.AtomicLong;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ApplicationTests {
	@Autowired
	private HechoService hechoService;

	@Autowired
	private ICategoriaRepository categoriaRepository;

	@Autowired
	private IHechoRepository hechoRepository;

	@Autowired
	private IAgregadorService agregadorService;

	@Autowired
	private IColeccionesRepository coleccionesRepository;
	private final AtomicLong idGenerator = new AtomicLong(1);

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
		assertEquals(-34.609653935084694, hecho.getLatitud());
		assertEquals(-58.392586274736125, hecho.getLongitud());
		assertEquals(categoria.getId(), hecho.getCategoriaId());
		assertEquals(TipoOrigen.CARGA_CONTRIBUYENTE, hecho.getOrigen());
		assertEquals(TipoFuente.DINAMICA, hecho.getTipoFuente());
	}

	@Test
	void testColeccionConHechosDeCualquierFuente(){
		Categoria granizoDeGranTamanio = new Categoria("Granizo de gran tamanio");
		categoriaRepository.guardar(granizoDeGranTamanio);

		CriterioDePertenencia criterioCategoria = new CriterioCategoria(granizoDeGranTamanio);
		Coleccion coleccion = new Coleccion("Granizo en X", "...", criterioCategoria);
		Fuente fuenteDummy = new Fuente("Dummy",TipoFuente.PROXY,"Jijoooooo");
		Hecho hechoDummy = new Hecho("Dummy", "...", granizoDeGranTamanio, new Ubicacion(-34.609653935084694, -58.392586274736125 ),
				TipoOrigen.CARGA_MANUAL, LocalDateTime.now(),fuenteDummy);

		coleccionesRepository.guardar(coleccion);
		coleccion.agregarHecho(hechoDummy);

		// Importar hechos dinámicamente.
		HechoInputDTO hechoInputDTO = new HechoInputDTO();
		hechoInputDTO.setLatitud(-34.609653935084694);
		hechoInputDTO.setLongitud(-58.392586274736125);
		hechoInputDTO.setCategoriaId(granizoDeGranTamanio.getId());
		hechoInputDTO.setFecha(LocalDateTime.now());
		hechoInputDTO.setTitulo("Granizo en Cordoba");
		hechoInputDTO.setDescripcion("...");

		hechoService.subirHecho(hechoInputDTO);

		// Importar hechos de una fuente estática.
		Fuente fuente = new Fuente("Test CSV", TipoFuente.ESTATICA, "src/main/ArchivosFuentesEstaticas/desastres_naturales_argentina.csv");
		fuente.setImportadorAdapter(new AdapterImportadorCSV());
		FuenteService fuenteServiceEstatica = new FuenteService();

		var hechosEstatico = fuenteServiceEstatica.importarHechosDeFuente(fuente);
		hechoRepository.guardar(hechosEstatico);

		// Importar hechos de una fuente proxy.
		Fuente fuenteProxy = new Fuente("Test Proxy", TipoFuente.PROXY);
		ImportadorProxyCatedra importadorProxy = new ImportadorProxyCatedra("https://api-ddsi.disilab.ar/public");
		fuente.setImportadorAdapter(new AdapterImportadorProxyCatedra(importadorProxy));
		FuenteService fuenteServiceProxy = new FuenteService();

		var hechosProxy = fuenteServiceProxy.importarHechosDeFuente(fuenteProxy);
		hechoRepository.guardar(hechosProxy);

		// El repositorio de hechos tiene hechos de todas las fuentes
		assertEquals(true,hechoRepository.buscarPorTipo(TipoFuente.DINAMICA));
		assertEquals(true,hechoRepository.buscarPorTipo(TipoFuente.ESTATICA));
		assertEquals(true, hechoRepository.buscarPorTipo(TipoFuente.PROXY));

		/// Interviene el agregador con el refresco de colecciones.
		agregadorService.refrescarColecciones();

		// La coleccion tiene hechos de todas las fuentes.
		assertEquals(true,coleccionesRepository.buscarPorTipo(coleccion, TipoFuente.PROXY));
		assertEquals(true,coleccionesRepository.buscarPorTipo(coleccion, TipoFuente.ESTATICA));
		assertEquals(true,coleccionesRepository.buscarPorTipo(coleccion, TipoFuente.DINAMICA));


	}
}
