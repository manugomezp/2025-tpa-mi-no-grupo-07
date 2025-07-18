package org.Agregador.schedulers;

import org.Agregador.helpers.IgualdadDeHechos.ComparadorSemanticoDeHechos;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.services.IAgregadorService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;


@Component
public class SeteoCriterioHechosSchedulers {

    private final ComparadorSemanticoDeHechos comparador;

    public SeteoCriterioHechosSchedulers(ComparadorSemanticoDeHechos comparador) {
        this.comparador = comparador;
    }

    @Scheduled(cron = "0 30 3 * * *") // todos los dias a las 3:30 AM
    public void refrescarComparacionHechos() { //Es un ejemplo de un test, hay q HACERLO DEPENDIENDO RESPUESTA DE JUANMA //TODO
        try {
            // Ejemplo: obtengo dos hechos (pueden venir de DB o donde sea)
            Hecho h1 = new Hecho("Incendio en puerto", "Un incendio destruyó depósitos");
            Hecho h2 = new Hecho("Fuego en zona portuaria", "Varias construcciones alcanzadas por el fuego");

            boolean iguales = comparador.sonEquivalentes(h1, h2);

            Logger.getLogger(SeteoCriterioHechosSchedulers.class.getName())
                    .info("¿Hechos equivalentes? " + iguales);

        } catch (Exception e) {
            Logger.getLogger(SeteoCriterioHechosSchedulers.class.getName())
                    .severe("Error en comparación de hechos: " + e.getMessage());
        }
    }
}