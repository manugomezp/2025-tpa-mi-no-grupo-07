package org.ServicioEstatico.models.entities;

import org.ServicioEstatico.models.entities.Coleccion.Categoria;
import org.ServicioEstatico.models.entities.Coleccion.Hecho;
import org.ServicioEstatico.models.entities.Coleccion.TipoOrigen;
import org.ServicioEstatico.models.entities.Coleccion.Ubicacion;
import org.ServicioEstatico.models.entities.ImportadorFuente;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AdapterImportadorCSV implements ImportadorFuente {
    ImportadorCSV importadorCSV;


    public AdapterImportadorCSV(){
        setImportadorCSV();
    }

    @Override
    public List<Hecho> importarFuente(String path){
        //Traigo los datos crudos del CSV
    List<String[]> dataCSV =  this.importadorCSV.ImportarArchivoCSV(path);

    List<Hecho> hechos = new ArrayList<>();
    
    // Salto la primera línea (headers) y proceso el resto
    for (int i = 1; i < dataCSV.size(); i++) {
        String[] fila = dataCSV.get(i);
        Hecho hecho = new Hecho(
            null,
            fila[0],
            fila[1],
            //fila[2],
            new Categoria(""),
            new Ubicacion(Double.parseDouble(fila[3]) , Double.parseDouble(fila[4])),
            TipoOrigen.CARGA_DATASET,
            LocalDateTime.parse(fila[5] + " 00:00:00", DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
        );
        
        hechos.add(hecho);
    }
    
    return hechos;
    }

    private void setImportadorCSV(){
        this.importadorCSV = new ImportadorCSV();
    }
}
