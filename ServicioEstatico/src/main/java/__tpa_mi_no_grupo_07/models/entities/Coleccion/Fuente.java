package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Fuente {
    private TipoFuente tipoFuente;
    private String ruta;

    public Fuente(TipoFuente tipoFuente, String ruta){
        this.tipoFuente = tipoFuente;
        this.ruta = ruta;
    }
    public Fuente(TipoFuente tipoFuente){
        this.tipoFuente = tipoFuente;
    }
}
