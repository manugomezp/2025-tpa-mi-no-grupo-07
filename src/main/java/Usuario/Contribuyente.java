package Usuario;

import Coleccion.Hecho;
import Coleccion.SolicitudDeElminacion;
import Coleccion.TipoOrigen;
import Coleccion.Ubicacion;
import CriteriosPertenencia.CriterioCategoria;

import java.time.LocalDateTime;

public class Contribuyente {

    String nombre;
    String apellido;
    Integer edad;


    public Contribuyente(String nombre) {
        this.nombre = nombre; //Unicamente el nombre es el campo obligatorio
    }

    private void solicitarEliminacion(Hecho hecho, String descripcion){
        SolicitudDeElminacion nuevaSolicitudEliminacion = new SolicitudDeElminacion(hecho,descripcion,this);
    }
    private Hecho subir(String titulo,String descripcion, String categoria, Ubicacion ubicacion,LocalDateTime fechaDelHecho){
        TipoOrigen origen = TipoOrigen.CARGA_MANUAL;
        return new Hecho(titulo,descripcion,categoria,ubicacion,origen,fechaDelHecho);
    }
}
