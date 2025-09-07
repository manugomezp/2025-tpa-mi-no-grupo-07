package org.ServicioEstadisticas.schedulers;

import org.ServicioEstadisticas.services.impl.ColeccionService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ObtenerEstadisticasScheduler {
    private final ColeccionService coleccionService;
    public ObtenerEstadisticasScheduler(ColeccionService coleccionService) {this.coleccionService = coleccionService;}

    @Scheduled(cron = "0 0 3 * * *")
    public void ObtenerEstadisticas() {
        coleccionService.obtenerColecciones().subscribe();
    }
}
