package ar.edu.utn.frba.dds.Fuentes;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import ar.edu.utn.frba.dds.Coleccion.TipoFuente;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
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
    public List<Hecho> importarHechos() {
        return this.importadorAdapter.importarCSV(this);
    }

}

