package __tpa_mi_no_grupo_07.test;


import org.Agregador.Application;
import org.Agregador.DetectorSpam.DetectorSpam;
import org.Agregador.controllers.AgregadorControllerAdministrativo;
import org.Agregador.controllers.AgregadorControllerPublico;

import org.Agregador.controllers.MetamapaController;
import org.Agregador.helpers.HaversineUtil;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.*;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioFecha;
import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.Agregador.models.repository.*;
import org.Agregador.models.repository.impl.*;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.Agregador.services.IAgregadorService;
import org.Agregador.services.IColeccionService;
import org.Agregador.services.IHechoService;
import org.Agregador.services.impl.*;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;


//@SpringBootTest(classes = Application.class)
class ApplicationTests {
	
//	@Autowired
//	private ICategoriaRepository categoriaRepository;
//	@Autowired
//	private ISolicitudEliminacionRepository solicitudEliminacionRepository;
//	private FuenteRepository fuenteRepository;
//
//	@Autowired
//	private AgregadorControllerAdministrativo agregadorAdministrativoController;
//
//	@Autowired
//	private MetamapaController metamapaController;
//
//	@Autowired
//	private IHechoRepository hechoRepository;
//
//	@Autowired
//	private IAgregadorService agregadorService;
//	@Autowired
//	private IHechoService hechoService;
//
//	@Autowired
//	private AServiceEstatica aServiceEstatica;
//
//	@Autowired
//	private AServiceDinamica aServiceDinamica;
//
//	@Autowired
//	private AServiceProxy aServiceProxy;
//
//	@Autowired
//	private IColeccionesRepository coleccionesRepository;
	// private final AtomicLong idGenerator = new AtomicLong(1);

    ICategoriaRepository categoriaRepository = new CategoriaRepository();
    ISolicitudEliminacionRepository solicitudEliminacionRepository = new SolicitudEliminacionRepository();
    FuenteRepository fuenteRepository = new FuenteRepository();
    IColeccionesRepository coleccionesRepository = new ColeccionesRepository();
    //MetamapaController metamapaController = new MetamapaController();
    NormalizadorStrings normalizador = new NormalizadorStrings();
    IHechoRepository hechoRepository = new HechoRepository();
    IAgregadorService agregadorService = new AgregadorService(hechoRepository, coleccionesRepository, categoriaRepository, normalizador);
    IHechoService hechoService = new HechoService(hechoRepository, mock(AServiceProxy.class), mock(HaversineUtil.class),normalizador );
    IColeccionService coleccionService = new ColeccionService(hechoRepository, coleccionesRepository, categoriaRepository, normalizador, fuenteRepository, mock(ICriterioDePertenenciaRepository.class));
    IAServiceSolicitudEliminacion solicitudService = new AServiceSolicitudEliminacion(solicitudEliminacionRepository, mock(UsuarioRepository.class), mock(AdministradorRepository.class), hechoRepository, mock(DetectorSpam.class));
    AgregadorControllerAdministrativo agregadorAdministrativoController = new AgregadorControllerAdministrativo(coleccionService, solicitudService);

//    AServiceEstatica aServiceEstatica = new AServiceEstatica();
//    AServiceDinamica aServiceDinamica = new AServiceDinamica();
//    AServiceProxy aServiceProxy = new AServiceProxy();



//	@Test
////	void contextLoads() {
////		assertNotNull(hechoService);
////		assertNotNull(categoriaRepository);
////		assertNotNull(hechoRepository);
////		assertNotNull(agregadorService);
////		assertNotNull(coleccionesRepository);
////		assertNotNull(fuenteRepository);
////	}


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
		Coleccion coleccion = mock(Coleccion.class);
		coleccion.setId(Long.parseLong("10"));

		Categoria cat1 = new Categoria("cat1");
		Categoria cat2 = new Categoria("cat1");

		Hecho hechoUno = new Hecho(Long.parseLong("111"),"-", "--", cat1, mock(Ubicacion.class), mock(LocalDateTime.class), mock(LocalDateTime.class),  mock(LocalDateTime.class),  mock(Fuente.class));
		Hecho hechoDos = new Hecho(Long.parseLong("222"),"-", "--", cat2, mock(Ubicacion.class), mock(LocalDateTime.class), mock(LocalDateTime.class),  mock(LocalDateTime.class),  mock(Fuente.class));
		Hecho hechoTres = new Hecho(Long.parseLong("333"),"-", "--", cat1, mock(Ubicacion.class), mock(LocalDateTime.class), mock(LocalDateTime.class),  mock(LocalDateTime.class),  mock(Fuente.class));

		coleccion.agregarHechos(List.of(hechoUno, hechoDos, hechoTres));
		List<HechoOutputDTO> hechos = agregadorAdministrativoController.obtenerHechosDeColeccion("10", "cat1", null, null, null, null, null, null);
		List<Long> dtoIds = hechos.stream().map(h -> Long.parseLong(h.getId())).toList();
		List<Long> hechoIds = List.of(hechoUno.getId(), hechoTres.getId());

		assertEquals(hechoIds, dtoIds);
	}

	@Test
	void altaBajaFuentesDeUnaColeccion(){
		Fuente fuente = new Fuente(TipoFuente.ESTATICA, "unaRuta");
		fuenteRepository.guardar(fuente);

		Fuente fuenteDos = new Fuente(TipoFuente.ESTATICA, "OtraRuta");
		fuenteRepository.guardar(fuenteDos);

		Coleccion coleccion = new Coleccion("Titulo","Descripcion", mock(CriterioDePertenencia.class));
		coleccion.agregarFuente(fuenteDos);

		coleccionesRepository.guardar(coleccion);

		assertEquals(coleccion.getFuentes(), List.of(fuenteDos));

		agregadorAdministrativoController.agregarFuente(coleccion.getId().toString(),"unaRuta");
		agregadorAdministrativoController.eliminarFuente(coleccion.getId().toString(),"OtraRuta");

		assertEquals(coleccion.getFuentes(), List.of(fuente));
	}



	@Test
	void aceptarRechazarSolicitudes(){
		SolicitudDeEliminacion soliElimA = new SolicitudDeEliminacion(Long.parseLong("1"), "Una descrip", "mgomezp");
		SolicitudDeEliminacion soliElimR = new SolicitudDeEliminacion(Long.parseLong("2"), "Una descrip", "mgomezp");

		solicitudEliminacionRepository.guardar(soliElimR);
		solicitudEliminacionRepository.guardar(soliElimA);

		agregadorAdministrativoController.aceptarSolicitud("1");
		assertNull(hechoRepository.buscarID(soliElimA.getHecho_id()));

		agregadorAdministrativoController.rechazarSolicitud("2");
        assertNotNull(hechoRepository.buscarID(soliElimR.getHecho_id()));
	}

	@Test
	void eliminarColeccion(){
		Coleccion coleccion = mock(Coleccion.class);
		coleccion.setId(Long.parseLong("77"));

		coleccionesRepository.guardar(coleccion);

		agregadorAdministrativoController.eliminarColeccion("77");

		assertNull(coleccionesRepository.buscarID(Long.parseLong("77")));
	}

	@Test
	void actualizarColeccion(){
		Coleccion coleccion = new Coleccion("UnTitulo", "unaDescripcion", mock(CriterioFecha.class));
		coleccion.setId(Long.parseLong("77"));

		coleccionesRepository.guardar(coleccion);

		ColeccionInputDTO dto = new ColeccionInputDTO(Long.parseLong("77"), "OtroTitulo", null);

		assertEquals("UnTitulo", coleccionesRepository.buscarID(Long.parseLong("77")).getTitulo());
		assertEquals("unaDescripcion", coleccionesRepository.buscarID(Long.parseLong("77")).getTitulo());
		agregadorAdministrativoController.actualizarColeccion(dto,"77");
		assertEquals("OtroTitulo", coleccionesRepository.buscarID(Long.parseLong("77")).getTitulo());
		assertEquals("unaDescripcion", coleccionesRepository.buscarID(Long.parseLong("77")).getDescripcion());

	}

	//TODO: API de Metamapa
	// TODO REVISAR
//	@Test
//	void obtenerHechosDeMetamapa(){
//		//TODO: Crear los Mock necesarios
//		var hechos = metamapaController.obtenerHechos();
//		assertNotNull(hechos);
//	}
//
//	@Test
//	void obtenerColeccionesDeMetamapa(){
//		//TODO: Crear los Mock necesarios
//		var colecciones = metamapaController.obtenerColecciones();
//		assertNotNull(colecciones);
//	}
//
//	@Test
//	void obtenerHechosDeColeccionDeMetamapa(){
//		//TODO: Crear los Mock necesarios
//		var hechos = metamapaController.obtenerHechosDeColeccion(1L);
//		assertNotNull(hechos);
//	}
//
//	@Test
//	void crearSolicitudDeMetamapa(){
//		//TODO: Crear los Mock necesarios
//		metamapaController.crearSolicitud(new SolicitudInputDTO(null, null, null));
//		assertEquals(1, solicitudEliminacionRepository.buscarATodos().size());
//	}
//
//	//API de Estatico, Dinámico y Proxy
//	@Test
//	void obtenerHechosDeEstatico(){
//		//TODO: Crear los Mock necesarios
//		var hechos = aServiceEstatica.obtenerHechosEstatica().block();
//		assertNotNull(hechos);
//	}
//
//	@Test
//	void obtenerHechosDeProxy(){
//		//TODO: Crear los Mock necesarios
//		var hechos = aServiceProxy.obtenerHechosProxy(null).block();
//		assertNotNull(hechos);
//	}
//
//
//
//	// @Test
//	// void obtenerHechosDeEstatico(){
//	// 	//TODO: Crear los Mock necesarios
//	// 	var hechos = hechoService.buscarHechos();
//	// 	assertNotNull(hechos);
//	// }




}
