package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.autoconfigure.web.reactive.function.client.WebClientSsl;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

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
    private WebClient webClient;

    public ImportadorProxyCatedra(String base_url, String api_key) {
        this.base_url = base_url;
        this.token = null;
        this.webClient = WebClient.builder()
            .baseUrl(base_url)
            .build();
    }

    private void login() {
        // Implementar llamada POST a /api/login con api_key
        // Guardar token recibido
    }

    public List<HechoDTO> obtenerHechos() {
        if (this.token == null) {
            login();
        }

        return webClient.get()
            .uri("/api/desastres")
            .header("Authorization", "Bearer " + this.token)
            .retrieve()
            .bodyToMono(List.class)
            .block();
    }
    
    public HechoDTO obtenerHechoPorId(String id) {
        if (this.token == null) {
            login();
        }
        
        return webClient.get()
            .uri("/api/desastres/{id}", id)
            .header("Authorization", "Bearer " + this.token)
            .retrieve()
            .bodyToMono(HechoDTO.class)
            .block();
    }
}
