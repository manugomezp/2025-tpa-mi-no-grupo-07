package org.Agregador.models.repository;

import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;

public interface IHechoRepository {
     void guardar(Hecho hecho);
     void guardar(List<Hecho> listaHechos);
     void borrar_por_ID(Long hecho_id);
     List<Hecho> buscarATodos();
     Hecho buscarID(Long id);
//     List<Hecho> buscarNoProcesados();
     void actualizar(Hecho hechoActualizado);
     List<Hecho> devuelveHechos(List<Long> id);
     Long obtenerIdHechoDinamico(Long idExterno);
     void borrarHechosPorFuente(Long idFuente);

}