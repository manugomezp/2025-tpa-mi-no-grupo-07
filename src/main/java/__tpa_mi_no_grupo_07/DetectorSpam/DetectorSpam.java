package __tpa_mi_no_grupo_07.DetectorSpam;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class DetectorSpam implements IDetectorDeSpam {

    private final Set<String> historial = new HashSet<>();
    private final int umbralRepeticion = 2; // Ajustable

    @Override
    public boolean esSpam(String texto) {
        String normalizado = normalizar(texto);
        long repeticiones = historial.stream()
                .filter(t -> similitud(normalizado, t) >= 0.9)
                .count();

        historial.add(normalizado);
        return repeticiones >= umbralRepeticion;
    }

    private String normalizar(String texto) {
        return texto
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    // Similitud basada en número de palabras comunes dividido por el total
    private double similitud(String t1, String t2) {
        Set<String> palabras1 = new HashSet<>(Arrays.asList(t1.split(" ")));
        Set<String> palabras2 = new HashSet<>(Arrays.asList(t2.split(" ")));

        Set<String> interseccion = palabras1.stream()
                .filter(palabras2::contains)
                .collect(Collectors.toSet());

        int totalPalabras = palabras1.size() + palabras2.size() - interseccion.size();

        return totalPalabras == 0 ? 1.0 : (double) interseccion.size() / totalPalabras;
    }
}