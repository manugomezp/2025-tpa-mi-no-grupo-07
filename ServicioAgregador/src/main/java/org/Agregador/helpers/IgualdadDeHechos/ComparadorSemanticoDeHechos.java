package org.Agregador.helpers.IgualdadDeHechos;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class ComparadorSemanticoDeHechos {
    @Getter
    private final double umbralCoincidencia;
    private final int longitudMinimaToken;
    private final double pesoOrdenPalabras;
    private final Map<String, Set<String>> cacheSinonimos;

    public ComparadorSemanticoDeHechos() {
        this(0.7, 3, 0.3);
    }

    public ComparadorSemanticoDeHechos(double umbralCoincidencia,
                                       int longitudMinimaToken,
                                       double pesoOrdenPalabras) {
        this.umbralCoincidencia = umbralCoincidencia;
        this.longitudMinimaToken = longitudMinimaToken;
        this.pesoOrdenPalabras = pesoOrdenPalabras;
        this.cacheSinonimos = new ConcurrentHashMap<>();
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
                if (t1.equals(t2) ||
                        t1.contains(t2) ||
                        t2.contains(t1) ||
                        sonSinonimos(t1, t2)) {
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
                if (tokens1.get(i + j).equals(tokens2.get(j)) ||
                        sonSinonimos(tokens1.get(i + j), tokens2.get(j))) {
                    coincidencias++;
                } else {
                    // Permite algunos desajustes
                    if (j + 1 < tokens2.size() &&
                            (tokens1.get(i + j).equals(tokens2.get(j + 1)) ||
                                    sonSinonimos(tokens1.get(i + j), tokens2.get(j + 1)))) {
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

    private boolean sonSinonimos(String palabra1, String palabra2) {
        if (palabra1.equals(palabra2)) return false;

        Set<String> sinonimos1 = obtenerSinonimos(palabra1);
        Set<String> sinonimos2 = obtenerSinonimos(palabra2);

        return sinonimos1.contains(palabra2) || sinonimos2.contains(palabra1);
    }

    private Set<String> obtenerSinonimos(String palabra) {
        if (cacheSinonimos.containsKey(palabra)) {
            return cacheSinonimos.get(palabra);
        }

        Set<String> sinonimos = new HashSet<>();
        sinonimos.add(palabra);

        try {
            // API 1: Datamuse API (funciona bien con español)
            String encodedPalabra = URLEncoder.encode(palabra, StandardCharsets.UTF_8);
            String urlStr = "https://api.datamuse.com/words?rel_syn=" + encodedPalabra + "&max=10";

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);
            connection.setRequestProperty("Accept", "application/json");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            if (connection.getResponseCode() == 200) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));

                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // Parsear JSON de Datamuse: [{"word":"sinonimo1"},{"word":"sinonimo2"}]
                String json = response.toString();
                Pattern pattern = Pattern.compile("\"word\"\\s*:\\s*\"([^\"]+)\"");
                Matcher matcher = pattern.matcher(json);

                while (matcher.find()) {
                    String termino = matcher.group(1).toLowerCase()
                            .replaceAll("[^a-záéíóúüñ]", "")
                            .trim();

                    if (termino.length() >= longitudMinimaToken &&
                            !termino.equals(palabra) &&
                            !termino.isEmpty()) {
                        sinonimos.add(termino);
                    }
                }
            }

            // Si no encontramos suficientes sinónimos, intentar con otra API
            if (sinonimos.size() <= 1) {
                Thread.sleep(100); // Pequeña pausa entre requests
                obtenerSinonimosDeSinonimosOnline(palabra, sinonimos);
            }

        } catch (Exception e) {
            System.err.println("Error obteniendo sinónimos para '" + palabra + "': " + e.getMessage());
        }

        cacheSinonimos.put(palabra, sinonimos);
        return sinonimos;
    }

    private void obtenerSinonimosDeSinonimosOnline(String palabra, Set<String> sinonimos) {
        try {
            // API alternativa para español
            String encodedPalabra = URLEncoder.encode(palabra, StandardCharsets.UTF_8);
            String urlStr = "https://www.sinonimosonline.com/" + encodedPalabra + "/";

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            if (connection.getResponseCode() == 200) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));

                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // Buscar sinónimos en el HTML (patrón simple)
                String html = response.toString();
                Pattern pattern = Pattern.compile(">([a-záéíóúüñ]{4,})<");
                Matcher matcher = pattern.matcher(html.toLowerCase());

                int count = 0;
                while (matcher.find() && count < 10) {
                    String termino = matcher.group(1);
                    if (!termino.equals(palabra) &&
                            termino.length() >= longitudMinimaToken &&
                            !sinonimos.contains(termino)) {
                        sinonimos.add(termino);
                        count++;
                    }
                }
            }
        } catch (Exception e) {
            // Silenciar errores de la API alternativa
        }
    }

    public void limpiarCache() {
        cacheSinonimos.clear();
    }
}