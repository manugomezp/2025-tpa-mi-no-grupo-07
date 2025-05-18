<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Fuentes/AdapterImportadorCSV.java
package ar.edu.utn.frba.dds.models.entities.Fuentes;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Categoria;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Ubicacion;
import ar.edu.utn.frba.dds.models.entities.Coleccion.TipoOrigen;

========
package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoOrigen;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Fuentes/AdapterImportadorCSV.java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AdapterImportadorCSV implements ImportadorFuente {
    ImportadorCSV importadorCSV;


    public AdapterImportadorCSV(){
        setImportadorCSV();
    }

    @Override
    public List<Hecho> importarCSV(Fuente fuente){
        //Traigo los datos crudos del CSV
    List<String[]> dataCSV =  this.importadorCSV.ImportarArchivoCSV(fuente.getRuta());

    List<Hecho> hechos = new ArrayList<>();
    
    // Salto la primera línea (headers) y proceso el resto
    for (int i = 1; i < dataCSV.size(); i++) {
        String[] fila = dataCSV.get(i);
        Hecho hecho = new Hecho(
            fila[0],
            fila[1],
            //fila[2],
            new Categoria(""),
            new Ubicacion(Double.parseDouble(fila[3]) , Double.parseDouble(fila[4])),
            TipoOrigen.CARGA_DATASET,
            LocalDate.parse(fila[5], DateTimeFormatter.ofPattern("dd/MM/yyyy")),
            fuente
        );
        
        hechos.add(hecho);
    }
    
    return hechos;
    }

    private void setImportadorCSV(){
        this.importadorCSV = new ImportadorCSV();
    }
}
