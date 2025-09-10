package org.ServicioEstadisticas.services.impl;



import org.ServicioEstadisticas.models.entities.Provincia;
import org.ServicioEstadisticas.models.repository.IProvinciaRepository;
import org.ServicioEstadisticas.services.IProvinciaSeederService;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.io.WKTReader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Service
public class ProvinciaSeederService implements IProvinciaSeederService {

    private final IProvinciaRepository provinciaRepository ;

    public ProvinciaSeederService(IProvinciaRepository provinciaRepository) {
        this.provinciaRepository = provinciaRepository;
    }
    @PostConstruct
    @Override
    public void seed() {
        if (provinciaRepository.count() > 0) {
            return; // no volver a sembrar si ya existen
        }

        try {
            var resource = new ClassPathResource("provincias.csv");
            try (var br = new BufferedReader(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                boolean header = true;
                WKTReader wktReader = new WKTReader();

                while ((line = br.readLine()) != null) {
                    if (header) { // saltar encabezado
                        header = false;
                        continue;
                    }

                    String[] parts = line.split(",", 2); // nombre, geometria
                    String nombre = parts[0].replace("\"", "");
                    String wkt = parts[1].replace("\"", "");

                    Geometry geom = wktReader.read(wkt);
                    MultiPolygon mp = (geom instanceof MultiPolygon)
                            ? (MultiPolygon) geom
                            : geom.getFactory().createMultiPolygon(new org.locationtech.jts.geom.Polygon[]{(org.locationtech.jts.geom.Polygon) geom});

                    Provincia p = new Provincia();
                    p.setNombre(nombre);
                    p.setGeometria(mp);

                    provinciaRepository.save(p);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error sembrando provincias", e);
        }
    }
}
