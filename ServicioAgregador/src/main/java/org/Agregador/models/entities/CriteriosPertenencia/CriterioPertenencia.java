package org.Agregador.models.entities.CriteriosPertenencia;

import jakarta.persistence.*;
import lombok.Getter;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;

@Getter
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class CriterioPertenencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    String nombreCriterio;

    abstract public List<Hecho> cumpleCriterio(List<Hecho> hechos);

    abstract public Boolean cumpleCriterio(Hecho hecho);
}
