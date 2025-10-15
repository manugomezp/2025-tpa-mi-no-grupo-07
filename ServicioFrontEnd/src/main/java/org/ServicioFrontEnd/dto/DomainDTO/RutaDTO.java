package org.ServicioFrontEnd.dto.DomainDTO;

import lombok.Data;

@Data
public class RutaDTO {
    private String nombre;
    private String ruta;

    public RutaDTO() {}

    public RutaDTO(String nombre, String ruta) {
        this.nombre = nombre;
        this.ruta = ruta;
    }
}