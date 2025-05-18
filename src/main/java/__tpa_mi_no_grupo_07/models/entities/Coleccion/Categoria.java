package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import lombok.Getter;

@Getter
public class Categoria {
    private Long id;
    String tipo;

    public Categoria(String tipo){
        this.tipo = tipo;
    }
}
