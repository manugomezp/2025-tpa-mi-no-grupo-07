package ar.edu.utn.frba.dds.Fuentes;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import java.util.List;


public interface ImportadorFuente {

    public List<Hecho> importarCSV(Fuente fuente);
}