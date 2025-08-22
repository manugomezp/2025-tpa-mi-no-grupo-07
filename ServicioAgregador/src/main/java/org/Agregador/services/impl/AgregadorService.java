package org.Agregador.services.impl;

import org.Agregador.models.dtos.ContenidoMultimediaDTO;
import org.Agregador.models.dtos.input.HechoDinamicoDTO;
import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.entities.Coleccion.*;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IAServiceDinamica;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.IAgregadorService;
import org.springframework.stereotype.Service;
import org.Agregador.helpers.NormalizadorStrings;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class AgregadorService implements IAgregadorService {
      //@Autowired
      private final IHechoRepository hechoRepository;
      //@Autowired
      private final IColeccionesRepository coleccionesRepository;
      //@Autowired
      public ICategoriaRepository categoriaRepository;


      public IAServiceDinamica serviceDinamica;

      public IAServiceEstatica serviceEstatica;
      //@Autowired
      public NormalizadorStrings normalizador;
      public IFuenteRepository fuenteRepository;


      // Dependencias inmutables; Mejor testeabilidad; Trata el warning 'field injection not recommended'
      public AgregadorService(IHechoRepository hechoRepository, IColeccionesRepository coleccionesRepository, IAServiceEstatica serviceEstatica,
                             IAServiceDinamica serviceDinamica, ICategoriaRepository categoriaRepository, NormalizadorStrings normalizador, IFuenteRepository fuente){
        this.hechoRepository = hechoRepository;
        this.coleccionesRepository = coleccionesRepository;
        this.categoriaRepository = categoriaRepository;
        this.normalizador = normalizador;
        this.serviceDinamica = serviceDinamica;
        this.serviceEstatica = serviceEstatica;
        this.fuenteRepository = fuente;

      }

      public Mono<List<Hecho>> InputsEstaticaToHechos(Mono<List<HechoEstaticoDTO>> dtos, TipoOrigen tipoOrigen) {
          return dtos
                  .flatMapMany(Flux::fromIterable)
                  .map(input -> InputEstaticaToHecho(input, tipoOrigen))
                  .collectList();
      }
      public Hecho InputEstaticaToHecho(HechoEstaticoDTO dto, TipoOrigen tipoOrigen) {
          Fuente fuente;
          Categoria categoria;
          String titulo = normalizador.normalizar(dto.getTitulo());
          String descr = normalizador.normalizar(dto.getDescripcion());
          String tipoCategoria = normalizador.normalizar(dto.getCategoria());
          if(!categoriaRepository.existe(tipoCategoria)) {
              categoria = new Categoria(tipoCategoria);
              categoriaRepository.guardar(categoria);
          }
          Ubicacion ubicacion = new Ubicacion(dto.getLatitud(), dto.getLongitud());
          LocalDateTime fechaDelHecho = LocalDateTime.parse(dto.getFecha_hecho());
          LocalDateTime fechaDeCarga = LocalDateTime.parse(dto.getCreated_at());

          if(!fuenteRepository.existe(dto.getRuta_fuente())){
              fuente = new Fuente(TipoFuente.ESTATICA, dto.getRuta_fuente());
              fuenteRepository.guardar(fuente);
          }
          else
              fuente = fuenteRepository.obtenerFuentePorRuta(dto.getRuta_fuente());
          return new Hecho(dto.getId(),titulo, descr, categoriaRepository.buscarTipo(tipoCategoria), ubicacion, tipoOrigen, fechaDelHecho, fechaDeCarga, fuente);

      }

    public Hecho InputDinamicaToHecho(HechoDinamicoDTO dto, TipoOrigen tipoOrigen) {
        Categoria categoria;
        String titulo = normalizador.normalizar(dto.getTitulo());
        String descr = normalizador.normalizar(dto.getDescripcion());
        String tipoCategoria = normalizador.normalizar(dto.getCategoria());
        if(!categoriaRepository.existe(tipoCategoria)) {
            categoria = new Categoria(tipoCategoria);
            categoriaRepository.guardar(categoria);
        }
        Ubicacion ubicacion = new Ubicacion(dto.getLatitud(), dto.getLongitud(), dto.getReferencia());

        LocalDateTime fechaDelHecho = LocalDateTime.parse(dto.getFechaDelHecho());
        LocalDateTime fechaDeCarga = LocalDateTime.parse(dto.getFechaDeCarga());
        LocalDateTime fechaActualizacion = LocalDateTime.parse(dto.getFechaDeActualizacion());

        List<ContenidoMultimedia> contenidosMultimedia = dto.getContenidoMultimedia().stream().map(this::mapperContenidoMultimedia).toList();

        return new Hecho(dto.getId(), titulo, descr, categoriaRepository.buscarTipo(tipoCategoria), ubicacion,tipoOrigen, fechaDelHecho, fechaDeCarga,  fechaActualizacion,  contenidosMultimedia);

    }
    public Mono<List<Hecho>> InputsDinamicaToHechos(Mono<List<HechoDinamicoDTO>> dtos, TipoOrigen tipoOrigen) {
        return dtos
                .flatMapMany(Flux::fromIterable)
                .map(input -> InputDinamicaToHecho(input, tipoOrigen))
                .collectList();
    }



      public Mono<List<Hecho>> GuardarHechos(List<Hecho> hechos) {
        return Flux.fromIterable(hechos)
                .doOnNext(hechoRepository::guardar)
                .then(Mono.just(hechos));
      }

      public Mono<List<Hecho>> ActualizarHechos(List<Hecho> hechos) {
        return null; //Flux.fromIterable(hechos);
        //TODO VERIFICAR CUANDO VIENE UN HECHO MODIFICADO DEL DINAMICO, REEMPLAZARLO Y NO CREARLO DE NUEVO (EDITARLO)
        // Agregar id del Dinamico, asi sabemos cual es el hecho editado
      }



      @Override
      public Mono<Void> refrescarColecciones() {
        return Flux.concat(
                        serviceEstatica.obtenerHechosEstatica()
                                .flatMapMany(inputs -> InputsEstaticaToHechos(Mono.just(inputs), TipoOrigen.CARGA_DATASET)
                                        .flatMapMany(Flux::fromIterable)),
                        serviceDinamica.obtenerHechosDinamica()
                                .flatMapMany(inputs -> InputsDinamicaToHechos(Mono.just(inputs), TipoOrigen.CARGA_CONTRIBUYENTE)
                                        .flatMapMany(Flux::fromIterable))
                )
                .collectList()
                .flatMap(this::GuardarHechos)
                .doOnNext(hechos -> {
                  List<Coleccion> colecciones = coleccionesRepository.buscarATodos();
                  colecciones.forEach(coleccion -> coleccion.agregarHechos(hechos));
                  colecciones.forEach(coleccionesRepository::actualizarColeccion);
                  hechos.forEach(hecho -> hecho.setProcesado(true));
                  hechos.forEach(hechoRepository::actualizar);
                })
                .onErrorResume(e -> {
                  // Logger del error
                  return Mono.empty();
                })
                .then();
      }

  // El admin acepta la solicitudDeEliminacion que involucra al hecho.
// Entonces, el FRONTEND envía el json con la info del hecho a eliminar
// Acá nos interesa el id del hecho, que nos va a llegar por el controller del Agregador.
//  @Override
//  public void eliminarHecho(Long hechoId) {
//    var hecho = this.hechoRepository.buscarID(hechoId);
//    hecho.setEliminado(true);
//    this.hechoRepository.actualizar(hecho);
//  }

  public ContenidoMultimedia mapperContenidoMultimedia (ContenidoMultimediaDTO dto){
    ContenidoMultimedia contenidoMultimedia= new ContenidoMultimedia();

    contenidoMultimedia.setRuta(dto.getRuta());
    TipoMultimedia tipo = TipoMultimedia.valueOf(dto.getTipo().toUpperCase());
    contenidoMultimedia.setTipo(tipo);

    return contenidoMultimedia;
  }

}


