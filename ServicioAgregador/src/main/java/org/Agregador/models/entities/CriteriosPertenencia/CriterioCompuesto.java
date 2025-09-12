package org.Agregador.models.entities.CriteriosPertenencia;

import jakarta.persistence.*;
import lombok.Getter;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@DiscriminatorValue("compuesto")
public class CriterioCompuesto extends CriterioPertenencia {


    @ManyToMany
    @JoinTable(name = "criterio_compuesto_id",
        joinColumns = @JoinColumn(name = "compuesto_id"),
        inverseJoinColumns = @JoinColumn(name = "criterio_id"))
    private List<CriterioPertenencia> criterios = new ArrayList<>();

    @Override
    public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
        for (CriterioPertenencia criterio : criterios) {
            hechos = criterio.cumpleCriterio(hechos);
        }
        return hechos;
    }

    @Override
    public Boolean cumpleCriterio(Hecho hecho) {
        return criterios.stream().allMatch(criterio -> criterio.cumpleCriterio(hecho));
    }

    public void addCriterio(CriterioPertenencia criterio) {
        criterios.add(criterio);
    }
}
