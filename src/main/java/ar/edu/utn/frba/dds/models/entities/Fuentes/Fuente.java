package ar.edu.utn.frba.dds.models.entities.Fuentes;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.entities.Coleccion.TipoFuente;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class Fuente {
    private String nombre;
    private TipoFuente tipo;
    @Getter
    private String ruta;
    @Setter
    private ImportadorFuente importadorAdapter;

    public Fuente(String nombre, TipoFuente tipo, String ruta) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ruta = ruta;
    }
    public Fuente(String nombre, TipoFuente tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ruta = null;
    }
    public List<Hecho> importarHechos() {
        return this.importadorAdapter.importarCSV(this);
    }

}

