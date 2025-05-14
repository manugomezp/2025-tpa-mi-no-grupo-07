package ar.edu.utn.frba.dds.models.repositories.impl;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.repositories.IHechosRepository;

import java.util.ArrayList;
import java.util.List;

public class HechosRepository implements IHechosRepository {
    private List<Hecho> hechos;
    //      Esta lista de hechos determina que la persistencia se va a hacer en memoria
    //      Si se tratara de una base de datos habría que tener un atributo que refiera
    //    a la base en que se quiere persistir, con las entidades relacionadas correspondientes.

    public HechosRepository(){
        this.hechos = new ArrayList<>();
    }

//    @Override
//    public Hecho buscarPor(Long id){
//        return this.hechos.stream().
//                filter(hecho -> hecho.getId().equals(id)).
//                findFirst().
//                orElse(null);
//    }
    @Override
    public void guardar(Hecho hecho) {
        hecho.setId((long) this.hechos.size());
        this.hechos.add(hecho);
    }

    @Override
    public void borrar(Hecho hecho) {
        this.hechos.remove(hecho);
    }

//    @Override
//    public List<Hecho> buscarATodos() {
//        return this.hechos;
//    }
}
