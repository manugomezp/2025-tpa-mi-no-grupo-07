package Fuentes;

import Coleccion.Hecho;
import Coleccion.Ubicacion;
import Coleccion.TipoOrigen;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import Fuentes.Fuente;

public class AdapterImportadorCSV implements ImportadorFuente{
    ImportadorCSV importadorCSV;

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
            fila[2],
            new Ubicacion(Double.parseDouble(fila[3]) , Double.parseDouble(fila[4])),
            TipoOrigen.CARGA_DATASET,
            LocalDateTime.parse(fila[5])
        );
        
        hechos.add(hecho);
    }
    
    return hechos;
    }
}
