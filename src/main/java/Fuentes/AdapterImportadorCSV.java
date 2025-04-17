package Fuentes;

import Coleccion.Hecho;
import Coleccion.Ubicacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import Fuentes.Fuente;

public class AdapterImportadorCSV {
    ImportadorCSV importadorCSV;

    public List<Hecho> importarCSV(Fuente fuente){
        //Traigo los datos crudos del CSV
    List<String[]> dataCSV =  this.importadorCSV.ImportarArchivoCSV(fuente.getRuta());

    List<Hecho> hechos = new ArrayList<>();
    
    // Salto la primera línea (headers) y proceso el resto
    for (int i = 1; i < dataCSV.size(); i++) {
        String[] fila = dataCSV.get(i);
        Hecho hecho = new Hecho();
        
        // Asumiendo que el orden de las columnas es: fecha, descripcion, ubicacion
        hecho.setFecha(LocalDateTime.parse(fila[0], DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        hecho.setDescripcion(fila[1]);
        hecho.setUbicacion(new Ubicacion(fila[2]));
        hecho.setOrigen(CARGA_DATASET);
        
        hechos.add(hecho);
    }
    
    return hechos;
    }
}
