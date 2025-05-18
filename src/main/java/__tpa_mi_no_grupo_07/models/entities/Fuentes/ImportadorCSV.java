<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Fuentes/ImportadorCSV.java
package ar.edu.utn.frba.dds.models.entities.Fuentes;
========
package __tpa_mi_no_grupo_07.models.entities.Fuentes;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Fuentes/ImportadorCSV.java
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class ImportadorCSV{


    // Estoy tomando parámetros ideales del TP... en caso que llegue a cambiar el separador o no haya headers, hay que actualizar acá
public List<String[]> ImportarArchivoCSV(String ruta) {
        try {
            //Creo el Objeto que va a leer el archivo CSV
            CSVReader csvReader = new CSVReader(new FileReader(ruta));
          
            List<String[]> datos = csvReader.readAll();
            csvReader.close();
            
            return datos;

        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo CSV: " + e.getMessage());
            return new ArrayList<>();
        } catch (CsvException e) {
            System.err.println("Error al procesar el archivo CSV: " + e.getMessage());
            return new ArrayList<>();
        }
    }

}
