package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;


@Repository
public class HechoRepository implements IHechoRepository {
    private List<Hecho> hechos;
    //      Esta lista de hechos determina que la persistencia se va a hacer en memoria
    //      Si se tratara de una base de datos habría que tener un atributo que refiera
    //    a la base en que se quiere persistir, con las entidades relacionadas correspondientes.
    private final AtomicLong idGenerator = new AtomicLong(1);
    public HechoRepository(){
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
        hecho.setId(idGenerator.getAndIncrement());
        this.hechos.add(hecho);
    }

    @Override
    public void borrar(Hecho hecho) {
        this.hechos.remove(hecho);
    }

    @Override
    public List<Hecho> buscarATodos() {
        return this.hechos;
    }

    @Override
    public Hecho buscarID(Long id) {
        return hechos.stream().filter(hecho -> Objects.equals(hecho.getId(), id))
            .findFirst()
            .orElse(null);
    }

    @Override
    public List<Hecho> buscarNoProcesados(){
        return this.hechos.stream().filter(hecho -> Objects.equals(hecho.getProcesado(),false)).toList();
    }

}

