package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoOrigen;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;
import __tpa_mi_no_grupo_07.models.dtos.external.proxy.ProxyResponse;
import lombok.Setter;

public class AdapterImportadorProxyMetamapa implements ImportadorFuente {

    @Setter
    ImportadorProxyMetamapa importador;

    public AdapterImportadorProxyMetamapa (ImportadorProxyMetamapa importadorProxy){
        setImportador(importadorProxy);
    }
    

    @Override
    public List<HechoDTO> importarFuente(Fuente fuente) {
        ProxyResponse hechosInput = importador.obtenerHechos();
        List<HechoDTO> hechos = new ArrayList<>();
        
        for (HechoDTO hechoDTO : hechosInput.getData()) {
            HechoDTO hecho = new HechoDTO();
            hecho.setId(hechoDTO.getId());
            hecho.setTitulo(hechoDTO.getTitulo());
            hecho.setDescripcion(hechoDTO.getDescripcion());
            hecho.setCategoria(hechoDTO.getCategoria());
            hecho.setLatitud(hechoDTO.getLatitud());
            hecho.setLongitud(hechoDTO.getLongitud());
            hecho.setFecha_hecho(hechoDTO.getFecha_hecho());
            hecho.setCreated_at(hechoDTO.getCreated_at());
            hecho.setUpdated_at(hechoDTO.getUpdated_at());

            hechos.add(hecho);
        }

        return hechos;
    }


    
}
