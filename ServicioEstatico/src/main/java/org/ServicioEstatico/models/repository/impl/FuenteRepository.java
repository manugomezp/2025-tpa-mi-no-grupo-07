package org.ServicioEstatico.models.repository.impl;

import org.ServicioEstatico.models.entities.Fuente;
import org.ServicioEstatico.models.repository.IFuenteRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;


@Repository
public class FuenteRepository implements IFuenteRepository{
    private List<Fuente> fuentes;

    public FuenteRepository(){
        this.fuentes = new ArrayList<>();
    }

    @Override
    public void guardar(Fuente fuente) {
        fuente.setId((Integer) this.fuentes.size());
        this.fuentes.add(fuente);
    }

    @Override
    public void borrar(Fuente fuente) {
        this.fuentes.remove(fuente);
    }

}
