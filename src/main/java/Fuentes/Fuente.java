package Fuentes;

import Coleccion.Hecho;
import Coleccion.TipoFuente;
import Coleccion.Ubicacion;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static Coleccion.TipoOrigen.CARGA_DATASET;

public class Fuente {
    private String nombre;
    private TipoFuente tipo;
    private String ruta;
    private List<Hecho> hechos;
    private ImportadorFuente importadorAdapter;

    public Fuente(String nombre, TipoFuente tipo, String ruta) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ruta = ruta;
        this.hechos = new ArrayList<>();
    }

    public String getRuta() {
        return ruta;
    }
    public void importarFuenteCSV(){
        
        this.setHechos(this.importadorAdapter.importarCSV(this));
    }

    public List<Hecho> getHechos(){
        return this.hechos;
    }

    public void setHechos(List<Hecho> i_hechos){
        this.hechos = i_hechos;
    }
//Importar fuente no podriamos hacer que devuelva una lista de hechos?

	public void setImportadorAdapter(ImportadorFuente importador) {
		// TODO Auto-generated method stub
		this.importadorAdapter = importador;
	}
}

