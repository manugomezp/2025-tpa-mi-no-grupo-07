package ar.edu.utn.frba.dds.models.entities.Coleccion;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Categoria {
    String tipo;

    @Setter
    Integer id;


    public Categoria(String tipo){
        this.tipo = tipo;
        //this.id = id;
    }
}
