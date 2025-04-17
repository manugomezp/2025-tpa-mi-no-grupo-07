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
    String nombre;
    TipoFuente tipo;
    String ruta;
    List<Hecho> hechos;
    

    public String getRuta() {
        return ruta;
    }
    public void importarFuente(){
        //TODO importadorFuente.importarFuente(self);
    }
//Importar fuente no podriamos hacer que devuelva una lista de hechos?
}

