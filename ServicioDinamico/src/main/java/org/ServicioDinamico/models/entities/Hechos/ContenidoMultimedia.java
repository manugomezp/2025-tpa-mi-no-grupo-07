package org.ServicioDinamico.models.entities.Hechos;

import jakarta.persistence.*;
import lombok.*;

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
    String ruta;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    TipoMultimedia tipo;



}
