package ar.edu.utn.frba.dds.models.entities.Fuentes;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;

import java.util.List;


public interface ImportadorFuente {

    public List<Hecho> importarCSV(Fuente fuente);
}