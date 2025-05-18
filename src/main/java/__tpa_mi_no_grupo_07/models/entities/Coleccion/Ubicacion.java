<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Coleccion/Ubicacion.java
package ar.edu.utn.frba.dds.models.entities.Coleccion;
========
package __tpa_mi_no_grupo_07.models.entities.Coleccion;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Coleccion/Ubicacion.java

public class Ubicacion {

  private String referencia;
  private double latitud;
  private double longitud;

  public Ubicacion(double latitud, double longitud) {
    this.latitud = latitud;
    this.longitud = longitud;
  }

  public boolean estaCerca(double otraLatitud, double otraLongitud, double distanciaMaximaKm) {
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

  public double getLatitud() {
    return latitud;
  }

  public double getLongitud() {
    return longitud;
  }
}
