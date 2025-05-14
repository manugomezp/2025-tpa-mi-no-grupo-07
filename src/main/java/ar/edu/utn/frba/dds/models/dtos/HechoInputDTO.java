package ar.edu.utn.frba.dds.models.dtos;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Categoria;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Ubicacion;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class HechoInputDTO {
    String titulo;
    String descripcion;
    Integer categoriaId;
    Ubicacion ubicacion;
    LocalDate fecha;
    //String lugar;
    //String fecha;

}
