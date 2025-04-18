package Usuario;

import Coleccion.Hecho;
import Coleccion.SolicitudDeEliminacion;
import Coleccion.TipoOrigen;
import Coleccion.Ubicacion;
import CriteriosPertenencia.CriterioCategoria;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalDate;

@Getter
@Setter
public class Contribuyente {

    private String nombre;
    private String apellido;
    private Integer edad;


    public Contribuyente(String nombre) {
        this.nombre = nombre; //Unicamente el nombre es el campo obligatorio
    }

    public SolicitudDeEliminacion solicitarEliminacion(Hecho hecho, String descripcion){
        SolicitudDeEliminacion nuevaSolicitudEliminacion = new SolicitudDeEliminacion(hecho,descripcion,this);
        return nuevaSolicitudEliminacion;
    }
    /*
    private Hecho subir(String titulo,String descripcion, String categoria, Ubicacion ubicacion,LocalDateTime fechaDelHecho){
        TipoOrigen origen = TipoOrigen.CARGA_MANUAL;
        return new Hecho(titulo,descripcion,categoria,ubicacion,origen,fechaDelHecho);
    }
    */

    public void subirHecho(String titulo,String descripcion, String categoria, Ubicacion ubicacion,LocalDate fechaDelHecho){
        TipoOrigen origen = TipoOrigen.CARGA_MANUAL;
        Hecho nuevoHecho = new Hecho(titulo,descripcion,categoria,ubicacion,origen,fechaDelHecho);
        // TODO Agregar el hecho a la fuente dinámica
    }
}
