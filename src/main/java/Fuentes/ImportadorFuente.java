package Fuentes;

import Coleccion.Hecho;
import Coleccion.Ubicacion;
import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static Coleccion.TipoOrigen.CARGA_DATASET;

public class ImportadorFuente {

    /*   Brunito querido, aca le pasamos la ruta en modo string, x eso no se si va a funcionar, abajo lo arranque con gpt
        public void  importarFuente(File archivoCsv) throws IOException {
            List<Hecho> hechos = new ArrayList<>();
            BufferedReader lector = new BufferedReader(new FileReader(archivoCsv));
            String linea = lector.readLine();
            linea = lector.readLine();
            while (linea!=null){
                String[] elementos = linea.split(",");
                String titulo = elementos[0];
                String descripcion = elementos[1];
                String categoria = elementos[2];
                double latitud = Double.parseDouble(elementos[3]);
                double longitud = Double.parseDouble(elementos[4]);
                LocalDateTime fechaDelHecho= LocalDateTime.parse(elementos[5]);
                Ubicacion ubicacion= new Ubicacion(latitud,longitud);

                Hecho hecho = new Hecho(titulo,descripcion,categoria,ubicacion, CARGA_DATASET,fechaDelHecho);

                hechos.add(hecho);

                linea = lector.readLine();
            }
            lector.close();

        }*/
    /*public void  importarFuente(Fuente fuente) throws IOException{
        return switch (fuente.tipo) {
            case ESTATICA ->
                    String String rutaFuente = fuente.getRuta();
                    List<Hecho> hechos = new ArrayList<>();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                    try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                        String linea;
                        boolean primera = true;

                        while ((linea = br.readLine()) != null) {
                            if (primera) {
                                primera = false; // saltar encabezado
                                continue;
                            }

                            String[] columnas = linea.split(",", -1); // -1 para incluir columnas vacías si las hay

                            if (columnas.length < 6) continue; // control de seguridad

                            String titulo = columnas[0].trim();
                            String descripcion = columnas[1].trim();
                            String categoria = columnas[2].trim();
                            double latitud = Double.parseDouble(columnas[3].trim());
                            double longitud = Double.parseDouble(columnas[4].trim());
                            Ubicacion ubicacion = new Ubicacion(latitud,longitud);
                            LocalDateTime fecha = LocalDateTime.parse(columnas[5].trim(), formatter);

                            Hecho hecho = new Hecho(titulo, descripcion, categoria, ubicacion, fecha);
                            hechos.add(hecho);
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    "Fuente estática seleccionada.";
            case DINAMICA -> "Fuente dinámica en uso.";
                            //TODO proximas entregas
            case PROXY   -> "Fuente tipo proxy activa.";
                            //TODO proximas entregas
        };
    }*/

}
