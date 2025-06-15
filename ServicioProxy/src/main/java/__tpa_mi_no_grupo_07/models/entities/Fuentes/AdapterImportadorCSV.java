package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoOrigen;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;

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
    public List<HechoDTO> importarFuente(Fuente fuente){
        //Traigo los datos crudos del CSV
    List<String[]> dataCSV =  this.importadorCSV.ImportarArchivoCSV(fuente.getRuta());

    List<HechoDTO> hechos = new ArrayList<>();
    
    // Salto la primera línea (headers) y proceso el resto
    for (int i = 1; i < dataCSV.size(); i++) {
        String[] fila = dataCSV.get(i);
        HechoDTO hecho = new HechoDTO();
        hecho.setTitulo(fila[0]);
        hecho.setDescripcion(fila[1]);
        hecho.setCategoria(fila[2]);
        hecho.setLatitud(Double.parseDouble(fila[3]));
        hecho.setLongitud(Double.parseDouble(fila[4]));
        hecho.setFecha_hecho(fila[5]);
        
        hechos.add(hecho);
    }
    
    return hechos;
    }

    private void setImportadorCSV(){
        this.importadorCSV = new ImportadorCSV();
    }
}
