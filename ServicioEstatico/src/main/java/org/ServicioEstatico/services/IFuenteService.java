package org.ServicioEstatico.services;

import java.util.List;

<<<<<<< HEAD:ServicioEstatico/src/main/java/__tpa_mi_no_grupo_07/services/IFuenteService.java
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.FuenteDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.RutaDTO;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
=======
import org.ServicioEstatico.models.dtos.Coleccion.HechoDTO;
import org.ServicioEstatico.models.dtos.Fuente.FuenteDTO;
import org.ServicioEstatico.models.dtos.Fuente.RutaDTO;
import org.ServicioEstatico.models.entities.Fuentes.Fuente;
>>>>>>> 2523ca7671089e66e2a88ab1be4587c95702a163:ServicioEstatico/src/main/java/org/ServicioEstatico/services/IFuenteService.java

public interface IFuenteService {

    void importarHechosDeFuente(Fuente fuente);

    public Long cargarFuente(String nombre, String ruta);
    public List<Long> cargarFuentes(List<RutaDTO> rutas);

    public List<HechoDTO> buscarHechos();

    public List<HechoDTO> buscarHechosDeFuente(String fuente_id);

    public void borrarHechos(List<HechoDTO> hechos);


    public void borrarHecho(Long hecho_id);

    public void borrarFuente(Long fuente_id);

    public Fuente DTOToFuente(FuenteDTO fuente);

    public List<Long> buscarFuentes();



    
}
