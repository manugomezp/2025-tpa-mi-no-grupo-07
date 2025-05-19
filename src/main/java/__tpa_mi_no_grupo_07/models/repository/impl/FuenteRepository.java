package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.models.repository.IFuenteRepository;

import java.util.ArrayList;
import java.util.List;

public class FuenteRepository implements IFuenteRepository{
    private List<Fuente> fuentes;

    public FuenteRepository(){
        this.fuentes = new ArrayList<>();
    }

    @Override
    public void guardar(Fuente fuente) {
        fuente.setId((long) this.fuentes.size());
        this.fuentes.add(fuente);
    }

    @Override
    public void borrar(Fuente fuente) {
        this.fuentes.remove(fuente);
    }

}
