package org.ServicioEstadisticas.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.locationtech.jts.geom.MultiPolygon;

@Setter
@Getter
@Entity
@Table(name = "provincia")

public class Provincia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="nombre")
    private String nombre;
    @Column(columnDefinition = "GEOMETRY")
    private MultiPolygon geometria;
}