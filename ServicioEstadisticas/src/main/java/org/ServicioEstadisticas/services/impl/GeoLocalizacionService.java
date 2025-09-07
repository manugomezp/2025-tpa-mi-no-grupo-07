package org.ServicioEstadisticas.services.impl;
import org.ServicioEstadisticas.models.entities.Provincia;
import org.ServicioEstadisticas.models.repository.IProvinciaRepository;
import org.ServicioEstadisticas.services.IGeoLocalizacionService;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

import java.util.List;

public class GeoLocalizacionService implements IGeoLocalizacionService {

    private IProvinciaRepository provinciaRepository;
    @Override
    public Provincia determinarProvincia(Double latitud, Double longitud) {
        Point punto = crearPunto(latitud, longitud);
        List<Provincia> provincias = provinciaRepository.get_all();
        return provincias.stream()
                .filter(provincia -> provincia.getGeometria().contains(punto))
                .findFirst()
                .orElse(null);
    }


    @Override
    public Point crearPunto(Double longitud, Double latitud) {
        GeometryFactory factory = new GeometryFactory(new PrecisionModel(), 4326);
        return factory.createPoint(new Coordinate(longitud, latitud));
    }
}
