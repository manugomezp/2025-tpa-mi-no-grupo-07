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
import reactor.core.scheduler.Schedulers;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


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
          String titulo = Optional.ofNullable(dto.getTitulo()).map(normalizador::normalizar).orElse(null);
          String descr = Optional.ofNullable(dto.getDescripcion()).map(normalizador::normalizar).orElse(null);
          String tipoCategoria = Optional.ofNullable(dto.getCategoria())
                  .map(normalizador::normalizar)
                  .orElse(null);
          if(tipoCategoria != null && !categoriaRepository.existe(tipoCategoria)) {
              categoria = new Categoria(tipoCategoria);
              categoriaRepository.guardar(categoria);
          }
          //System.out.println("ESTOY A PUNTO DE ROMPER EN ESTATICA" );
          Ubicacion ubicacion = new Ubicacion(dto.getLatitud(), dto.getLongitud());

          LocalDateTime fechaDelHecho = Optional.ofNullable(dto.getFecha_hecho())
                  .map(LocalDateTime::parse)
                  .orElse(null);
          LocalDateTime fechaDeCarga = Optional.ofNullable(dto.getCreated_at())
                  .map(LocalDateTime::parse)
                  .orElse(null);
          LocalDateTime fechaActualizacion = Optional.ofNullable(dto.getUpdated_at())
                  .map(LocalDateTime::parse)
                  .orElse(null);

          if(dto.getRuta_fuente() != null && !fuenteRepository.existe(dto.getRuta_fuente())){
              fuente = new Fuente(TipoFuente.ESTATICA, dto.getRuta_fuente());
              fuenteRepository.guardar(fuente);
          }
          else
              fuente = fuenteRepository.obtenerFuentePorRuta(dto.getRuta_fuente());
          //System.out.println("NO ROMPO PORQUE ACEPTO NULLS, GIL" );
          return new Hecho(dto.getId(),titulo, descr, categoriaRepository.buscarTipo(tipoCategoria), ubicacion, tipoOrigen, fechaDelHecho, fechaDeCarga, fechaActualizacion, fuente);

      }

    public Hecho InputDinamicaToHecho(HechoDinamicoDTO dto, TipoOrigen tipoOrigen) {
        Categoria categoria = null;
        if(hechoRepository.obtenerIdHechoDinamico(dto.getId()) != null){
            // Si entra acá, significa que el hecho que llega es una nueva versión de uno que YA FUE cargado.
            Long idHechoDinamico = hechoRepository.obtenerIdHechoDinamico(dto.getId());
            hechoRepository.borrar_por_ID(idHechoDinamico);
        }
        String titulo = Optional.ofNullable(dto.getTitulo()).map(normalizador::normalizar).orElse(null);
        String descr = Optional.ofNullable(dto.getDescripcion()).map(normalizador::normalizar).orElse(null);
        String tipoCategoria = Optional.ofNullable(dto.getCategoria())
                .map(normalizador::normalizar)
                .orElse(null);
        if(tipoCategoria != null && !categoriaRepository.existe(tipoCategoria)) {
            categoria = new Categoria(tipoCategoria);
            categoriaRepository.guardar(categoria);
        }

        Ubicacion ubicacion = new Ubicacion(dto.getLatitud(), dto.getLongitud(), dto.getReferencia());
        LocalDateTime fechaDelHecho = Optional.ofNullable(dto.getFechaDelHecho())
                .map(LocalDateTime::parse)
                .orElse(null);
        LocalDateTime fechaDeCarga = Optional.ofNullable(dto.getFechaDeCarga())
                .map(LocalDateTime::parse)
                .orElse(null);
        LocalDateTime fechaActualizacion = Optional.ofNullable(dto.getFechaDeActualizacion())
                .map(LocalDateTime::parse)
                .orElse(null);

        List<ContenidoMultimedia> contenidosMultimedia = Optional.ofNullable(dto.getContenidoMultimedia()).orElse(Collections.emptyList())
                .stream()
                .map(this::mapperContenidoMultimedia)
                .toList();

        return new Hecho(dto.getId(), titulo, descr, categoria, ubicacion ,tipoOrigen, fechaDelHecho, fechaDeCarga,  fechaActualizacion,  contenidosMultimedia);

    }
    public Mono<List<Hecho>> InputsDinamicaToHechos(Mono<List<HechoDinamicoDTO>> dtos, TipoOrigen tipoOrigen) {
        return dtos
                .flatMapMany(Flux::fromIterable)
                .map(input -> InputDinamicaToHecho(input, tipoOrigen))
                .collectList();
    }


// IMPLEMENTACIÓN DEPRECADA PERO QUEDA COMENTADA POR LAS DUDAS!
//      public Mono<List<Hecho>> GuardarHechos(List<Hecho> hechos) {
//        System.out.println("LA CANTIDAD DE HECHOS ES DE " + hechos.size());
//        return Flux.fromIterable(hechos)
//                .doOnNext(hechoRepository::guardar)
//                .then(Mono.just(hechos));
//      }


//    public Mono<List<Hecho>> ActualizarHechos(List<Hecho> hechos) {
//        return null; //Flux.fromIterable(hechos);
//        //TODO VERIFICAR CUANDO VIENE UN HECHO MODIFICADO DEL DINAMICO, REEMPLAZARLO Y NO CREARLO DE NUEVO (EDITARLO)
//        // Agregar id del Dinamico, asi sabemos cual es el hecho editado
//    }

//    private Mono<Void> GuardarHechos(List<Hecho> hechos) {
//                System.out.println("LA CANTIDAD DE HECHOS ES DE " + hechos.size());
//                return Mono.fromRunnable(() -> {
//                    hechos.forEach(hechoRepository::guardar);
//                    //List<Coleccion> colecciones = coleccionesRepository.buscarATodos();
////                  colecciones.forEach(coleccion -> coleccion.agregarHechos(hechos));
////                  colecciones.forEach(coleccionesRepository::actualizarColeccion);
//                    hechos.forEach(hecho -> hecho.setProcesado(true));
//                    hechos.forEach(hechoRepository::actualizar);
//                })
//                        .subscribeOn(Schedulers.boundedElastic())
//            .then();
//       }

    private Mono<Void> GuardarHechos(List<Hecho> hechos) {
        System.out.println("LA CANTIDAD DE HECHOS ES DE " + hechos.size());

        return Flux.fromIterable(hechos)
              //  .publishOn(Schedulers.boundedElastic())
                // La línea de arriba es para cambiar el hilo de ejecución, pero creo no es necesario para nuestro propósito
                .map(hecho -> {

                    //     System.out.println("Guardando en thread: " + Thread.currentThread().getName());
                    hechoRepository.guardar(hecho);
//                    List<Coleccion> colecciones = coleccionesRepository.buscarATodos();
//                    colecciones.forEach(coleccion -> coleccion.agregarHecho(hecho));
//                    colecciones.forEach(coleccionesRepository::actualizarColeccion);
                    //  System.out.println("Guardado: " + hecho.getId());
                    hecho.setProcesado(true);
//                    System.out.println("SIZE HECHOS EN REPO: " + hechoRepository.buscarATodos().size());
//                    System.out.println("Repo en GuardarHechos: " + hechoRepository.hashCode());

                    //  hechoRepository.actualizar(hecho);
                    return hecho;
                })
                .then();
    }


      @Override
      public Mono<Void> refrescarColecciones() {
          return Flux.concat(
                          serviceDinamica.obtenerHechosDinamica()
                                  .doOnNext(inputs -> System.out.println(">>> Llegaron inputs DINAMICA: " + inputs))
                                  .flatMapMany(inputs -> InputsDinamicaToHechos(Mono.just(inputs), TipoOrigen.CARGA_CONTRIBUYENTE)
                                          .flatMapMany(Flux::fromIterable)),
                          serviceEstatica.obtenerHechosEstatica()
                                  .doOnNext(inputs -> System.out.println(">>> Llegaron inputs ESTATICA: " + inputs))
                                  .flatMapMany(inputs -> InputsEstaticaToHechos(Mono.just(inputs), TipoOrigen.CARGA_DATASET)
                                          .flatMapMany(Flux::fromIterable))
                  )
                  .collectList()
                  .flatMap(this::GuardarHechos)
                  .onErrorResume(e -> {
                      System.err.println("Error en refrescarColecciones: " + e.getMessage());
                      System.out.println(">>> Se capturó un error en refrescarColecciones <<<");
                      // Logger del error
                      return Mono.empty();
                  });
      }

//        private Mono<List<Hecho>> GuardarHechos(List<Hecho> hechos) {
//        System.out.println("LA CANTIDAD DE HECHOS ES DE " + hechos.size());
//        return Mono.fromRunnable(() -> hechos.forEach(hechoRepository::guardar));
//    }
//
//
//      public Mono<Void> refrescarColecciones() {
//        return Flux.concat(
//                        serviceDinamica.obtenerHechosDinamica()
//                                .doOnNext(inputs -> System.out.println(">>> Llegaron inputs DINAMICA: " + inputs))
//                                .flatMapMany(inputs -> InputsDinamicaToHechos(Mono.just(inputs), TipoOrigen.CARGA_CONTRIBUYENTE)
//                                        .flatMapMany(Flux::fromIterable)),
//                        serviceEstatica.obtenerHechosEstatica()
//                                .doOnNext(inputs -> System.out.println(">>> Llegaron inputs ESTATICA: " + inputs))
//                                .flatMapMany(inputs -> InputsEstaticaToHechos(Mono.just(inputs), TipoOrigen.CARGA_DATASET)
//                                        .flatMapMany(Flux::fromIterable))
//                )
//                .collectList()
//                .flatMap(this::GuardarHechos)
//                .doOnNext(hechos -> {
////                  List<Coleccion> colecciones = coleccionesRepository.buscarATodos();
////                  colecciones.forEach(coleccion -> coleccion.agregarHechos(hechos));
////                  colecciones.forEach(coleccionesRepository::actualizarColeccion);
//                  hechos.forEach(hecho -> hecho.setProcesado(true));
//                  hechos.forEach(hechoRepository::actualizar);
//                })
//
//                .onErrorResume(e -> {
//                    System.err.println("Error en refrescarColecciones: " + e.getMessage());
//                  // Logger del error
//                   return Mono.empty();
//                })
//                .then();
//      }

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



