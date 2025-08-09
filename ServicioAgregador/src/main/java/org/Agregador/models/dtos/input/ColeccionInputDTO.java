package org.Agregador.models.dtos.input;



import lombok.Getter;

import java.util.List;

@Getter
public class ColeccionInputDTO {

    Long coleccionId;
    String titulo;
    String descripcion;
    List<Long> hechosId;
    List<String> criterioDePertenenciaId;
    String longitud;
    String latitud;
    String distanciaMaximaEnKm;
    String tipoCategoria;
    String fecha_inicio;
    String fecha_fin;

}
