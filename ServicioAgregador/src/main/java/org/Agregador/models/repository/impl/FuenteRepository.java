package org.Agregador.models.repository.impl;

import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.repository.IFuenteRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class FuenteRepository implements IFuenteRepository {
    private List<Fuente> fuentes;
    @Override
    public Fuente obtenerFuentePorId(Integer id){
        return fuentes.stream().filter(fuente -> fuente.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Fuente obtenerFuentePorRuta(String ruta) {
        return fuentes.stream().filter(fuente -> fuente.getRuta().equals(ruta)).findFirst().orElse(null);
    }
    @Override
    public List<Fuente> buscarATodos() {
        return this.fuentes;
    }

    @Override
    public Boolean existeFuente(Integer id){
        return fuentes.stream().anyMatch(fuente -> fuente.getId().equals(id));
    }
}