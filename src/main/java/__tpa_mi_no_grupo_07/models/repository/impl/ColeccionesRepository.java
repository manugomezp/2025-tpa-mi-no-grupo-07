package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Coleccion;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.repository.IColeccionesRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Repository;


@Repository
public class ColeccionesRepository implements IColeccionesRepository {
    private List<Coleccion> colecciones;

    public ColeccionesRepository(){
        this.colecciones = new ArrayList<>();
    }

    @Override
    public void guardar(Coleccion coleccion){
        coleccion.setId((Integer) this.colecciones.size());
        this.colecciones.add(coleccion);
    }

    @Override
    public void borrar(Coleccion coleccion) {
        this.colecciones.remove(coleccion);
    }

    @Override
    public List<Coleccion> buscarATodos() {
        return this.colecciones;
    }

    @Override
    public Coleccion buscarID(Integer id) {
        return colecciones.stream().filter(coleccion -> Objects.equals(coleccion.getId(), id))
                .findFirst()
                .orElse(null);
    }
}
