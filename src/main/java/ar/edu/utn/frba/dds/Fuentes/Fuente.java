package ar.edu.utn.frba.dds.Fuentes;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import ar.edu.utn.frba.dds.Coleccion.TipoFuente;
import ar.edu.utn.frba.dds.Coleccion.Ubicacion;
import lombok.Getter;
import lombok.Setter;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static ar.edu.utn.frba.dds.Coleccion.TipoOrigen.CARGA_DATASET;

public class Fuente {
    private String nombre;
    private TipoFuente tipo;
    @Getter
    private String ruta;
    @Getter
    @Setter
    private List<Hecho> hechos;
    @Setter
    private ImportadorFuente importadorAdapter;

    public Fuente(String nombre, TipoFuente tipo, String ruta) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ruta = ruta;
        this.hechos = new ArrayList<>();
    }

//    public String getRuta() {
//        return ruta;
//    }
    public void importarFuenteCSV(){
        this.setHechos(this.importadorAdapter.importarCSV(this));
    }

//    public List<Hecho> getHechos(){
//        return this.hechos;
//    }

//    public void setHechos(List<Hecho> i_hechos){
//        this.hechos = i_hechos;
//    }
// Importar fuente no podriamos hacer que devuelva una lista de hechos?

	// public void setImportadorAdapter(ImportadorFuente importador) {
	// 	// TODO Auto-generated method stub
	// 	this.importadorAdapter = importador;
	// }
}

