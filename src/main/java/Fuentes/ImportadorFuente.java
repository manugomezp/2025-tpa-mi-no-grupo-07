package Fuentes;

import Coleccion.Hecho;
import java.util.List;


public interface ImportadorFuente {

    public List<Hecho> importarCSV(Fuente fuente);
}