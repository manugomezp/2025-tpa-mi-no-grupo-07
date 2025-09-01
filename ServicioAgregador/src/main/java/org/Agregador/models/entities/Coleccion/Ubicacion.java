package org.Agregador.models.entities.Coleccion;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name="ubicacion")
public class Ubicacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String referencia;

    @Column(nullable=false)
    private final Double latitud;

    @Column(nullable=false)
    private final Double longitud;

  public Ubicacion(Double latitud, Double longitud) {
    this.latitud = latitud;
    this.longitud = longitud;
  }
    public Ubicacion(Double latitud, Double longitud,  String referencia) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.referencia = referencia;
    }

  public boolean estaCerca(Double otraLatitud, Double otraLongitud, Double distanciaMaximaKm) {
    double radioTierra = 6371; // Radio de la Tierra en kilómetros

    double dLat = Math.toRadians(otraLatitud - this.latitud);
    double dLon = Math.toRadians(otraLongitud - this.longitud);

    double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
        Math.cos(Math.toRadians(this.latitud)) * Math.cos(Math.toRadians(otraLatitud)) *
            Math.sin(dLon / 2) * Math.sin(dLon / 2);

    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    double distancia = radioTierra * c;

    return distancia <= distanciaMaximaKm;
  }

}
