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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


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
  // Si no existe una instancia de fuente que tenga ese url se crea.

  public List<Hecho> ListaInputsToHechos(List<HechoInputDTO> inputHechos, TipoOrigen tipoOrigen){
    return inputHechos.stream().map(input -> InputDTOToHecho(input, tipoOrigen)).toList();
  }
  @Override
  public void refrescarColecciones() {
    List<Hecho> hechosDinamicos = ListaInputsToHechos(Objects.requireNonNull(serviceDinamica.getHechosDinamica().block()), TipoOrigen.CARGA_CONTRIBUYENTE);
    List<Hecho> hechosEstaticos = ListaInputsToHechos(Objects.requireNonNull(serviceEstatica.getHechosEstatica().block()), TipoOrigen.CARGA_DATASET);
    List<Hecho> noProcesados = new ArrayList<>();
    noProcesados.addAll(hechosDinamicos);
    noProcesados.addAll(hechosEstaticos);
    hechoRepository.guardar(noProcesados);

    //  List<Hecho> hechos_no_procesados = this.hechoRepository.buscarNoProcesados();
    List<Coleccion> colecciones = coleccionesRepository.buscarATodos();
    colecciones.forEach(coleccion -> coleccion.agregarHechos(noProcesados));
    colecciones.forEach(coleccion -> coleccionesRepository.actualizarColeccion(coleccion));
    noProcesados.forEach(hecho -> hecho.setProcesado(true));
    noProcesados.forEach(hecho -> hechoRepository.actualizar(hecho));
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


}