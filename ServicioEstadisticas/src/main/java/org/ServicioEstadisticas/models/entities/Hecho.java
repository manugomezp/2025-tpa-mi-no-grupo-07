package org.ServicioEstadisticas.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Setter
@Getter
@Table(name="hecho")
public class Hecho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "coleccion")
    Long coleccion;
    @ManyToOne(cascade = CascadeType.ALL)
    Provincia provincia;
    @Column(name = "categoria")
    String categoria;
    @Column(name="fecha_del_hecho")
    LocalDateTime fechaDelHecho;

    public Hecho(Long coleccion, Provincia provincia, String categoria, LocalDateTime fechaDelHecho) {
        this.coleccion = coleccion;
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaDelHecho = fechaDelHecho;
    }
}