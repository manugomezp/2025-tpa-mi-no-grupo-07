package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Coleccion;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;
import __tpa_mi_no_grupo_07.models.repository.IColeccionesRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;


@Repository
public class ColeccionesRepository implements IColeccionesRepository {
    private List<Coleccion> colecciones;
    private final AtomicLong idGenerator = new AtomicLong(1);
    public ColeccionesRepository(){
        this.colecciones = new ArrayList<>();
    }

    @Override
    public void guardar(Coleccion coleccion){
        coleccion.setId(idGenerator.getAndIncrement());
        coleccion.generarHandle(coleccion.getId());
        if (existeHandle(coleccion.getHandle())) {
            throw new IllegalArgumentException("El handle ya está en uso.");
        }
        this.colecciones.add(coleccion);
    }

    public boolean existeHandle(String handle) {
        return colecciones.stream().anyMatch(c -> c.getHandle().equalsIgnoreCase(handle));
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
    public Coleccion buscarID(Long id) {
        return colecciones.stream().filter(coleccion -> Objects.equals(coleccion.getId(), id))
                .findFirst()
                .orElse(null);
    }
    @Override
    public void actualizarColeccion(Coleccion coleccion) {
        for (int i = 0; i < colecciones.size(); i++) {
            if (Objects.equals(colecciones.get(i).getId(), coleccion.getId())) {
                colecciones.set(i, coleccion);
                return;
            }
        }
        throw new IllegalArgumentException("No se encontró la colección con id: " + coleccion.getId());
    }

    @Override
    public Coleccion buscarPorHandle(String handle) {
        return colecciones.stream()
                .filter(c -> c.getHandle().equalsIgnoreCase(handle))
                .findFirst()
                .orElse(null);
    }

    public Boolean buscarPorTipo( Coleccion coleccion, TipoFuente tipoFuente){
        return coleccion.getHechos().stream().anyMatch(hecho -> Objects.equals(hecho.getTipoFuente(), tipoFuente));
    }
}
