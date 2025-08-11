package __tpa_mi_no_grupo_07.test;


import org.Agregador.Application;
import org.Agregador.controllers.AgregadorControllerAdministrativo;
import org.Agregador.controllers.AgregadorControllerPublico;

import org.Agregador.controllers.MetamapaController;
import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.TipoConsenso;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioFecha;
import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.ISolicitudEliminacionRepository;
import org.Agregador.services.IAgregadorService;
import org.Agregador.services.IHechoService;
import org.Agregador.services.impl.AServiceDinamica;
import org.Agregador.services.impl.AServiceEstatica;
import org.Agregador.services.impl.AServiceProxy;

import org.Agregador.services.impl.ColeccionService;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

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

		Coleccion coleccion = new Coleccion("--", "..",mock(CriterioFecha.class), TipoConsenso.MAYORIA_ABSOLUTA);
		coleccion.setId(Long.parseLong("1"));
		agregadorAdministrativoController.modificarConsensoDeColeccion("1","MULITPLES_MENCIONES");

		assertEquals(TipoConsenso.MULTIPLES_MENCIONES, coleccion.getTipoConsenso());
	}


	@Test
	void crearUnaColeccion() {
		ColeccionService coleccionService = mock(ColeccionService.class);
		ColeccionInputDTO coleccionInputDTO = mock(ColeccionInputDTO.class);
		Coleccion coleccion = mock(Coleccion.class);

		when(coleccionService.dtoToColeccion(coleccionInputDTO)).thenReturn(coleccion);

		agregadorAdministrativoController.crearColeccion(coleccionInputDTO);
		assertNotNull(coleccionesRepository.buscarATodos());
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
		SolicitudDeEliminacion soliElimA = new SolicitudDeEliminacion(Long.parseLong("1"), "Una descrip", "mgomezp");
		SolicitudDeEliminacion soliElimR = new SolicitudDeEliminacion(Long.parseLong("2"), "Una descrip", "mgomezp");

		solicitudEliminacionRepository.guardar(soliElimR);
		solicitudEliminacionRepository.guardar(soliElimA);

		agregadorAdministrativoController.aceptarSolicitud("1");
		assertNull(hechoRepository.buscarID(soliElimA.getHecho_id()));

		agregadorAdministrativoController.rechazarSolicitud("2");
        assertNotNull(hechoRepository.buscarID(soliElimR.getHecho_id()));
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
