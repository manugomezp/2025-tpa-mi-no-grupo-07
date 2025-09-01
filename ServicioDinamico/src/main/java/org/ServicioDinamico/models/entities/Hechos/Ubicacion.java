package org.ServicioDinamico.models.entities.Hechos;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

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

  public Ubicacion(double latitud, double longitud) {

    this.latitud = latitud;
    this.longitud = longitud;
  }



  public double getLatitud() {
    return latitud;
  }

  public double getLongitud() {
    return longitud;
  }
}
