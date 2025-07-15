package org.Agregador.models.entities.Coleccion;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Fuente {
    private TipoFuente tipoFuente;
    private String ruta;
    private Integer id;

    public Fuente(TipoFuente tipoFuente, String ruta){
        this.tipoFuente = tipoFuente;
        this.ruta = ruta;
    }
    public Fuente(TipoFuente tipoFuente){
        this.tipoFuente = tipoFuente;
    }
}
