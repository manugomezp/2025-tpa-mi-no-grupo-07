package org.ServicioEstatico.models.entities;

import org.ServicioEstatico.models.entities.Coleccion.Hecho;
import org.ServicioEstatico.models.entities.Coleccion.TipoFuente;
import lombok.Getter;
import lombok.Setter;

public class Fuente {
    @Getter
    @Setter
    private Integer id;
    private String nombre;
    @Getter
    private TipoFuente tipo = TipoFuente.ESTATICA;
    @Getter
    private String ruta;
    //@Getter
    //@Setter
    //private List<Hecho> hechos;
    @Setter
    @Getter
    private ImportadorFuente importadorAdapter;



    public Fuente(String nombre, String ruta) {
        this.nombre = nombre;
        this.ruta = ruta;
   //     this.hechos = new ArrayList<>();
    }

    public Fuente(String nombre) {
        this.nombre = nombre;
     //   this.hechos = new ArrayList<>();
    }
//    public String getRuta() {
//        return ruta;
//    }
    //public void importarFuente(){
       // this.setHechos(this.importadorAdapter.importarFuente(this));
    //}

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

