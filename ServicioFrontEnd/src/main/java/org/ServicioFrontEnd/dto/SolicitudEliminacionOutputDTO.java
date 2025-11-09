package org.ServicioFrontEnd.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class SolicitudEliminacionOutputDTO {
    private Long hechoId; // ID del hecho asociado

    private String descripcion; // El motivo de eliminación detallado

    private String nombreUsuario; // El nombre del usuario solicitante

    private LocalDateTime fechaCreacion; // Fecha en la que se creó la solicitud
}
