package org.ServicioEstadisticas.services;

import org.ServicioEstadisticas.models.entities.Provincia;
import org.locationtech.jts.geom.Point;

public interface IGeoLocalizacionService {
    Provincia determinarProvincia(Double latitud,Double longitud);
    Point crearPunto(Double longitud, Double latitud);
}
