package org.ServicioFrontEnd.dto.DomainDTO;

import lombok.Data;

@Data
public class SolicitudEliminacionDTO {
    Long idHecho;
    String tituloHecho;
    String descripcion;
    String nombreUsuario;
}
