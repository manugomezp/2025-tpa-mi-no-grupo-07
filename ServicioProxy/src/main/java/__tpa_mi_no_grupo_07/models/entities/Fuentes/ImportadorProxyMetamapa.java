package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import java.util.List;
import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.external.proxy.ProxyResponse;
import lombok.Getter;
import lombok.Setter;
import lombok.Value;

//@Component
public class ImportadorProxyMetamapa {
    @Getter
    @Setter
    private String base_url;
    // Poner esto en un config
    private String email = "ddsi@gmail.com";
    private String password = "ddsi2025*";
    private String token;
    private WebClient webClient;

    public ImportadorProxyMetamapa(String base_url) {
        this.base_url = base_url;
        this.token = null;
        this.webClient = WebClient.builder()
            .baseUrl(base_url)
            .build();
    }

    private void login() {
        Map<String, String> loginBody = Map.of(
            "email", this.email,
            "password", this.password
        );
        
        Map<String, Object> response = webClient.post()
            .uri("/api/login")
            .bodyValue(loginBody)
            .retrieve()
            .bodyToMono(Map.class)
            .block();
            
        Map<String, Object> data = (Map<String, Object>) response.get("data");


        this.token = data.get("access_token").toString();
    }

    public List<HechoDTO> obtenerHechos(Map<String, String> params) {
        if (this.token == null) {
            login();
        }
        
        return webClient.get()
            .uri(uriBuilder -> uriBuilder.path("/hechos")
                .queryParams(new org.springframework.util.LinkedMultiValueMap<>(params))
                .build())
            .header("Authorization", "Bearer " + this.token)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<List<HechoDTO>>() {})
            .block();
    }

    public List<Object> obtenerColecciones() {
        if (this.token == null) {
            login();
        }

        return webClient.get()
            .uri("/colecciones")
            .header("Authorization", "Bearer " + this.token)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<List<Object>>() {})
            .block();
    }

    public List<HechoDTO> obtenerHechosDeColeccion(String identificador, Map<String, String> params) {
        if (this.token == null) {
            login();
        }

        return webClient.get()
            .uri(uriBuilder -> uriBuilder.path("/colecciones/{identificador}/hechos")
                .build(identificador))
            .queryParams(new org.springframework.util.LinkedMultiValueMap<>(params))
            .header("Authorization", "Bearer " + this.token)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<List<HechoDTO>>() {})
            .block();
    }

    public Map<String, Object> crearSolicitudEliminacion(Map<String, Object> solicitudBody) {
        if (this.token == null) {
            login();
        }

        return webClient.post()
            .uri("/solicitudes")
            .header("Authorization", "Bearer " + this.token)
            .bodyValue(solicitudBody)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
            .block();
    }
}
