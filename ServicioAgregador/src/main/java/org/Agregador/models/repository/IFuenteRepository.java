package org.Agregador.models.repository;

import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.repository.impl.FuenteRepository;

import java.util.List;

public interface IFuenteRepository {
     Fuente obtenerFuentePorId(Long id);
     Fuente obtenerFuentePorRuta(String ruta);
   //  Boolean existeFuente(Long id);
     List<Fuente> buscarATodos();
     void guardar(Fuente fuente);
     Boolean existe(String ruta);
     List<Fuente> obtenerFuentes(List<Long> fuentesId);
     Fuente obtenerFuenteDinamica();
     void eliminar(Long id);

}
