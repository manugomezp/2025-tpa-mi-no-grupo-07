package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.DinamicoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.EstaticoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.*;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IAgregadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class AgregadorService implements IAgregadorService {

  @Autowired
  private IHechoRepository hechoRepository;
  @Autowired
  private IColeccionesRepository coleccionesRepository;
  @Autowired
  private ICategoriaRepository categoriaRepository;

  // Principio de immplementación webClient para Fuente estática y dinámica
  private WebClient estaticaWebClient;
  private WebClient dinamicaWebClient;

  public AgregadorService(WebClient.Builder webClientBuilder) {
    this.estaticaWebClient = webClientBuilder.baseUrl("https://dummyjson.com").build();
    this.dinamicaWebClient = webClientBuilder.baseUrl("https://dummyjson.com").build();
  }

  public Mono<List<HechoInputDTO>> getHechosEstatica() {
    return estaticaWebClient
            .get()
            .uri("/hechos")
            .retrieve()
            .bodyToMono(EstaticoJsonHechosResponseDTO.class)
            .map(EstaticoJsonHechosResponseDTO::getHechos);
  }
  public Hecho InputDTOToHecho(HechoInputDTO hechoInputDto, TipoOrigen tipoOrigen, TipoFuente tipoFuente){
    String titulo = hechoInputDto.getTitulo();
    String descr = hechoInputDto.getDescripcion();
    Long catId = hechoInputDto.getCategoriaId();
    Ubicacion ubicacion = new Ubicacion(hechoInputDto.getLatitud(), hechoInputDto.getLongitud());
    LocalDateTime fechaDelHecho = hechoInputDto.getFechaDelHecho();


    return new Hecho(titulo,descr,  categoriaRepository.buscarID(catId),ubicacion, tipoOrigen, fechaDelHecho, tipoFuente);
  }

  public List<Hecho> ListaInputsToHechos(List<HechoInputDTO> inputHechos, TipoOrigen tipoOrigen, TipoFuente tipoFuente ){
    return inputHechos.stream().map(input -> InputDTOToHecho(input, tipoOrigen, tipoFuente ) ).toList();
  }


  public Mono<List<HechoInputDTO>> getHechosDinamica() {
    return dinamicaWebClient
            .get()
            .uri("/hechos")
            .retrieve()
            .bodyToMono(DinamicoJsonHechosResponseDTO.class)
            .map(DinamicoJsonHechosResponseDTO::getHechos);
  }
  //  public void refrescarColecciones(){
//      // Traemos los hechos no procesados, y las colecciones
//      List<Hecho> hechos_no_procesados = this.hechoRepository.buscarNoProcesados();
//      List<Coleccion> colecciones = this.coleccionesRepository.buscarATodos();
//      //Agregamos los hechos que correspondan a cada coleccion y las guardamos(actualizamos)
//      colecciones.forEach(coleccion -> {coleccion.agregarHechos(hechos_no_procesados);});
//      colecciones.forEach(coleccion -> coleccionesRepository.actualizarColeccion(coleccion));
//      // Seteamos los hechos como procesados, y los actualizamos
//      hechos_no_procesados.forEach(hecho -> hecho.setProcesado(true));
//      hechos_no_procesados.forEach(hecho -> hechoRepository.actualizar(hecho));
//  }

  // Se hace un GET para cada API que exponen los Servicios de las Fuentes
  // Debo buscar los hechos de cada fuente excepto la PROXY, que se obtienen en tiempo real
  public void refrescarColecciones(){

    List<HechoInputDTO> hechosDinamicos = (List<HechoInputDTO>) getHechosDinamica();
    List<HechoInputDTO> hechosEstaticos = (List<HechoInputDTO>) getHechosDinamica();
    hechoRepository.guardar(ListaInputsToHechos(hechosDinamicos, TipoOrigen.CARGA_CONTRIBUYENTE, TipoFuente.DINAMICA));
    hechoRepository.guardar(ListaInputsToHechos(hechosEstaticos, TipoOrigen.CARGA_DATASET, TipoFuente.ESTATICA));
    /// En lugar de verificar que el hecho haya sido procesado antes de ponerlo en una colección, podemos pedirle a las
    // fuentes que NO envíen hechos procesados.
    // TODO métodos para que cada hecho termine en la colección que corresponde
  }






  @Override
  public List<HechoOutputDTO> buscarHechos() {
    var hechos = this.hechoRepository.buscarATodos();
    return hechos.stream().map(this::hechoToDTO).toList();
  }

  @Override
  public HechoOutputDTO buscarHechoPorID(Long hecho_id) {
    var hecho = this.hechoRepository.buscarID(hecho_id);
    return hechoToDTO(hecho);
  }

  private HechoOutputDTO hechoToDTO(Hecho hecho) {
    var hechoDTO = new HechoOutputDTO();
    hechoDTO.setId(hecho.getId());
    hechoDTO.setCategoria(hecho.getCategoria().getTipo());
    hechoDTO.setFechaDelHecho(hecho.getFechaDelHecho().toString());
    hechoDTO.setDescripcion(hecho.getDescripcion());
    hechoDTO.setLatitud(hecho.getUbicacion().getLatitud());
    hechoDTO.setLongitud(hecho.getUbicacion().getLongitud());
    hechoDTO.setTitulo(hecho.getTitulo());
    hechoDTO.setFechaDeCarga(hecho.getFechaDeCarga().toString());
    hechoDTO.setFechaDeActualizacion(hecho.getFechaActualizacion().toString());
    return hechoDTO;
  }





  // El admin acepta la solicitudDeEliminacion que involucra al hecho.
  // Entonces, el FRONTEND envía el json con la info del hecho a eliminar
  // Acá nos interesa el id del hecho, que nos va a llegar por el controller del Agregador.
  @Override
  public void eliminarHecho(Long hechoId) {
    this.hechoRepository.buscarID(hechoId).setEliminado(true);
    // El hecho se 'oculta' para que no sea agregado a nuevas colecciones,
    // pero qué hacemos con aquellos hechos que ya están en alguna/s coleccion/es?
    // Se debe buscar en cada colección si está el hecho y en caso de que estuviera
    // se debe eliminar de la colección.
    this.coleccionesRepository.eliminarHechoDeColecciones(hechoId);
  }

}

