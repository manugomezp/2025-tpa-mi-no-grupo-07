package org.Agregador.models.entities.Coleccion;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class ContenidoMultimedia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="ruta")
    String ruta;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    TipoMultimedia tipo;
}
