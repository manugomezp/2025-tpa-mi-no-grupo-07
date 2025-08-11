package __tpa_mi_no_grupo_07.test;


import org.Agregador.Application;
import org.Agregador.controllers.AgregadorControllerAdministrativo;
import org.Agregador.controllers.AgregadorControllerPublico;
import org.Agregador.controllers.EstaticaController;
import org.Agregador.controllers.MetamapaController;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.ISolicitudEliminacionRepository;
import org.Agregador.services.IAgregadorService;
import org.Agregador.services.IHechoService;
import org.Agregador.services.impl.AServiceDinamica;
import org.Agregador.services.impl.AServiceEstatica;
import org.Agregador.services.impl.AServiceProxy;
import org.Agregador.services.impl.AgregadorService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest(classes = Application.class)
class ApplicationTests {
	
	@Autowired
	private ICategoriaRepository categoriaRepository;
	@Autowired
	private ISolicitudEliminacionRepository solicitudEliminacionRepository;

	@Autowired
	private AgregadorControllerAdministrativo agregadorAdministrativoController;
	@Autowired
	private AgregadorControllerPublico agregadorPublicoController;

	@Autowired
	private MetamapaController metamapaController;

	@Autowired
	private IHechoRepository hechoRepository;

	@Autowired
	private IAgregadorService agregadorService;
	@Autowired
	private IHechoService hechoService;

	@Autowired
	private AServiceEstatica aServiceEstatica;

	@Autowired
	private AServiceDinamica aServiceDinamica;

	@Autowired
	private AServiceProxy aServiceProxy;

	@Autowired
	private IColeccionesRepository coleccionesRepository;
	// private final AtomicLong idGenerator = new AtomicLong(1);

	@Test
	void contextLoads() {
		assertNotNull(hechoService);
		assertNotNull(categoriaRepository);
		assertNotNull(hechoRepository);
		assertNotNull(agregadorService);
		assertNotNull(coleccionesRepository);
	}

//	@Test
//	void seleccionarModoNavegacion(){
//		//TODO: Crear los Mock necesarios
//
//		// Deberíamos también mostrar el cambio a modo irrestricto??
//		agregadorAdministrativoController.configurarNavegacion("1L", "MULTIPLES_MENCIONES");
//		assertEquals("MULTIPLES_MENCIONES", coleccionesRepository.buscarID(1L).getTipoConsenso().toString());
//	}

	@Test
	void agregarYModificarAlgoritmoDeConsenso(){
		//TODO: Crear los Mock necesarios
		agregadorAdministrativoController.modificarConsensoDeColeccion("1L", "MULTIPLES_MENCIONES");
		assertEquals("MULTIPLES_MENCIONES", coleccionesRepository.buscarID(1L).getTipoConsenso().toString());
	}


	@Test
	void operacionesCRUDSobreColecciones(){
		//TODO: Crear los Mock necesarios
		agregadorAdministrativoController.agregarFuente("1L", "rutaFuente");
		assertEquals(1, coleccionesRepository.buscarID(1L).getFuentes().size());
		agregadorAdministrativoController.eliminarFuente("1L", "rutaFuente");
		assertEquals(0, coleccionesRepository.buscarID(1L).getFuentes().size());

	}

	@Test
	void obtenerHechosDeColeccion(){
		//TODO: Crear los Mock necesarios
		var hechos = agregadorAdministrativoController.obtenerHechosDeColeccion("1L", null, null, null, null, null, null, null);	
		assertFalse(hechos.isEmpty());
	}

	@Test
	void manejoDeFuentesDeAplicacion(){
		//TODO: Crear los Mock necesarios
		agregadorAdministrativoController.agregarFuente("1L", "rutaFuente");
		assertEquals(1, coleccionesRepository.buscarID(1L).getFuentes().size());
		agregadorAdministrativoController.eliminarFuente("1L", "rutaFuente");
		assertEquals(0, coleccionesRepository.buscarID(1L).getFuentes().size());
	}

	@Test
	void manejoDeSolicitudes(){
		//TODO: Crear mock de 2 solicitudes
		agregadorAdministrativoController.aceptarSolicitud("1L"); 
		assertEquals(1, solicitudEliminacionRepository.buscarATodos().size());
		agregadorAdministrativoController.rechazarSolicitud("1L");
		assertEquals(0, solicitudEliminacionRepository.buscarATodos().size());
	}

	//TODO: API de Metamapa
	@Test
	void obtenerHechosDeMetamapa(){
		//TODO: Crear los Mock necesarios
		var hechos = metamapaController.obtenerHechos();
		assertNotNull(hechos);
	}

	@Test
	void obtenerColeccionesDeMetamapa(){
		//TODO: Crear los Mock necesarios
		var colecciones = metamapaController.obtenerColecciones();
		assertNotNull(colecciones);
	}

	@Test
	void obtenerHechosDeColeccionDeMetamapa(){
		//TODO: Crear los Mock necesarios
		var hechos = metamapaController.obtenerHechosDeColeccion(1L);
		assertNotNull(hechos);
	}

	@Test
	void crearSolicitudDeMetamapa(){
		//TODO: Crear los Mock necesarios
		metamapaController.crearSolicitud(new SolicitudInputDTO(null, null, null));
		assertEquals(1, solicitudEliminacionRepository.buscarATodos().size());
	}

	//API de Estatico, Dinámico y Proxy
	@Test
	void obtenerHechosDeEstatico(){
		//TODO: Crear los Mock necesarios
		var hechos = aServiceEstatica.obtenerHechosEstatica().block();
		assertNotNull(hechos);
	}

	@Test
	void obtenerHechosDeProxy(){
		//TODO: Crear los Mock necesarios
		var hechos = aServiceProxy.obtenerHechosProxy(null).block();
		assertNotNull(hechos);
	}
	


	// @Test
	// void obtenerHechosDeEstatico(){
	// 	//TODO: Crear los Mock necesarios
	// 	var hechos = hechoService.buscarHechos();
	// 	assertNotNull(hechos);
	// }




}
