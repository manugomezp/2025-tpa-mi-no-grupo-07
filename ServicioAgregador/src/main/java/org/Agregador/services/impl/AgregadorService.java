package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.*;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IAServiceDinamica;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.IAgregadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.Agregador.helpers.NormalizadorStrings;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class AgregadorService implements IAgregadorService {

  @Autowired
  public IHechoRepository hechoRepository;
  @Autowired
  public IColeccionesRepository coleccionesRepository;
  @Autowired
  public ICategoriaRepository categoriaRepository;
  public IAServiceDinamica serviceDinamica;
  public IAServiceEstatica serviceEstatica;
  @Autowired
  public NormalizadorStrings normalizador;
  // Provisoriamente, instanciamos la clase Fuente acá abajo.
  public IFuenteRepository fuenteRepository;

  public Hecho InputDTOToHecho(HechoInputDTO hechoInputDto, TipoOrigen tipoOrigen){
    // Normalizamos título y descripción
    Fuente fuente;
    String titulo = normalizador.normalizar(hechoInputDto.getTitulo());
    String descr = normalizador.normalizar(hechoInputDto.getDescripcion());
    Long catId = hechoInputDto.getCategoriaId();
    Ubicacion ubicacion = new Ubicacion(hechoInputDto.getLatitud(), hechoInputDto.getLongitud());
    LocalDateTime fechaDelHecho = hechoInputDto.getFechaDelHecho();

    if(!fuenteRepository.existeFuente(hechoInputDto.getFuenteId()))
      fuente = new Fuente(TipoFuente.ESTATICA, hechoInputDto.getRuta());
    else
      fuente = fuenteRepository.obtenerFuentePorId(hechoInputDto.getFuenteId());

    return new Hecho(titulo,descr,  categoriaRepository.buscarID(catId),ubicacion, tipoOrigen, fechaDelHecho, fuente);
  }

  public Mono<List<Hecho>> ListaInputsToHechos(Mono<List<HechoInputDTO>> inputHechos, TipoOrigen tipoOrigen) {
    return inputHechos
            .flatMapMany(Flux::fromIterable)
            .map(input -> InputDTOToHecho(input, tipoOrigen))
            .collectList();
  }
  public Mono<List<Hecho>> GuardarHechos(List<Hecho> hechos) {
    return Flux.fromIterable(hechos)
            .doOnNext(hechoRepository::guardar)
            .then(Mono.just(hechos));
  }

  @Override
  public Mono<Void> refrescarColecciones() {
    return Flux.concat(
                    serviceEstatica.obtenerHechosEstatica()
                            .flatMapMany(inputs -> ListaInputsToHechos(Mono.just(inputs), TipoOrigen.CARGA_DATASET)
                                    .flatMapMany(Flux::fromIterable)),
                    serviceDinamica.obtenerHechosDinamica()
                            .flatMapMany(inputs -> ListaInputsToHechos(Mono.just(inputs), TipoOrigen.CARGA_CONTRIBUYENTE)
                                    .flatMapMany(Flux::fromIterable))
            )
            .collectList()
            .flatMap(this::GuardarHechos)
            .doOnNext(hechos -> {
              List<Coleccion> colecciones = coleccionesRepository.buscarATodos();
              colecciones.forEach(coleccion -> coleccion.agregarHechos(hechos));
              colecciones.forEach(coleccion -> coleccionesRepository.actualizarColeccion(coleccion));
              hechos.forEach(hecho -> hecho.setProcesado(true));
              hechos.forEach(hechoRepository::actualizar);
            })
            .onErrorResume(e -> {
              // Logger del error
              return Mono.empty();
            })
            .then();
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
    var hecho = this.hechoRepository.buscarID(hechoId);
    hecho.setEliminado(true);
    this.hechoRepository.actualizar(hecho);
  }

}


