package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import lombok.Getter;
import lombok.Setter;
import lombok.Value;

@Component
public class ImportadorProxyCatedra {
    @Getter
    @Setter
    private String base_url;
    private String email = "ddsi@gmail.com";
    private String password = "ddsi2025*";
    private String token;

    public ImportadorProxyCatedra(String base_url, String api_key) {
        this.base_url = base_url;
        this.token = null;
    }

    private void login() {
        // Implementar llamada POST a /api/login con api_key
        // Guardar token recibido
    }

    public HechoDTO obtenerHecho(){
        if (this.token == null) {
            login();
        }

        return null;
    }
    
    public HechoDTO obtenerHechoPorId(String id) {
        if (this.token == null) {
            login();
        }
        
        // Implementar llamada GET a /api/desastres/{id}
        // Transformar respuesta a Hecho
        return null;
    }
}
