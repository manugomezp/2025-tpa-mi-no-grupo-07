package org.Agregador.helpers.IgualdadDeHechos;

import lombok.Getter;
import net.sf.extjwnl.dictionary.Dictionary;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
@Component
public class ComparadorSemanticoDeHechos {
    // V1
    @Getter
    private final double umbralCoincidencia;
    private final int longitudMinimaToken;
    private final double pesoOrdenPalabras;

    public ComparadorSemanticoDeHechos() {
        this(0.7, 3, 0.3); // Valores por defecto
    }

    public ComparadorSemanticoDeHechos(double umbralCoincidencia,
                                       int longitudMinimaToken,
                                       double pesoOrdenPalabras) {
        this.umbralCoincidencia = umbralCoincidencia;
        this.longitudMinimaToken = longitudMinimaToken;
        this.pesoOrdenPalabras = pesoOrdenPalabras;
    }

    public boolean sonHechosRelacionados(String titulo1, String titulo2) {
        return calcularSimilitud(titulo1, titulo2) >= umbralCoincidencia;
    }

    public double calcularSimilitud(String titulo1, String titulo2) {
        // Preprocesamiento avanzado
        List<String> tokens1 = normalizarYFiltrar(titulo1);
        List<String> tokens2 = normalizarYFiltrar(titulo2);

        // Similitud por palabras compartidas
        double similitudTokens = calcularSimilitudTokens(tokens1, tokens2);

        // Similitud por secuencias comunes
        double similitudSecuencias = calcularSimilitudSecuencia(tokens1, tokens2);

        // Combinación ponderada
        return (similitudTokens * (1 - pesoOrdenPalabras)) +
                (similitudSecuencias * pesoOrdenPalabras);
    }

    private List<String> normalizarYFiltrar(String texto) {
        // Normalización más agresiva
        String normalizado = texto.toLowerCase()
                .replaceAll("[^a-záéíóúüñ\\s]", "")
                .replaceAll("\\b(el|la|los|las|un|una|de|en|a|por|con)\\b", "");

        return Arrays.stream(normalizado.split("\\s+"))
                .filter(token -> token.length() >= longitudMinimaToken)
                .toList();
    }

    private double calcularSimilitudTokens(List<String> tokens1, List<String> tokens2) {
        if (tokens1.isEmpty() || tokens2.isEmpty()) return 0.0;

        Set<String> set1 = new HashSet<>(tokens1);
        Set<String> set2 = new HashSet<>(tokens2);

        // Coincidencia parcial de tokens (substrings)
        int coincidencias = 0;
        for (String t1 : set1) {
            for (String t2 : set2) {
                if (t1.contains(t2) || t2.contains(t1)) {
                    coincidencias++;
                    break;
                }
            }
        }

        int maxTokens = Math.max(set1.size(), set2.size());
        return (double) coincidencias / maxTokens;
    }

    private double calcularSimilitudSecuencia(List<String> tokens1, List<String> tokens2) {
        // Versión mejorada que encuentra secuencias parciales
        int maxCoincidencias = 0;
        for (int i = 0; i < tokens1.size(); i++) {
            int coincidencias = 0;
            for (int j = 0; j < tokens2.size() && (i + j) < tokens1.size(); j++) {
                if (tokens1.get(i + j).equals(tokens2.get(j))) {
                    coincidencias++;
                } else {
                    // Permite algunos desajustes
                    if (j + 1 < tokens2.size() && tokens1.get(i + j).equals(tokens2.get(j + 1))) {
                        coincidencias++;
                        j++;
                    }
                }
            }
            if (coincidencias > maxCoincidencias) {
                maxCoincidencias = coincidencias;
            }
        }

        return (double) maxCoincidencias / Math.max(tokens1.size(), tokens2.size());
    }
}
