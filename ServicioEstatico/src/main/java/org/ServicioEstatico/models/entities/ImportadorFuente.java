package org.ServicioEstatico.models.entities;

import org.ServicioEstatico.models.entities.Coleccion.Hecho;
import java.util.List;


public interface ImportadorFuente {

    public List<Hecho> importarFuente(Fuente fuente);
    // public List<Hecho> importarHechosProxy();
    // public List<Hecho> importarColeccionProxy();
}