package Coleccion;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static Coleccion.TipoOrigen.CARGA_DATASET;

public class Fuente {
    String nombre;
    TipoFuente tipo;
    String ruta;
    List<Hecho> hechos;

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



    }
//Importar fuente no podriamos hacer que devuelva una lista de hechos?
}
//Comentario de prueba
