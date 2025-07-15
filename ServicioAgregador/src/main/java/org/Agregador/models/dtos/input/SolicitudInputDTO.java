package org.Agregador.models.dtos.input;

import lombok.Getter;
import lombok.Setter;
import org.Agregador.models.entities.SolicitudDeEliminacion.TipoEstado;
import org.Agregador.models.entities.Usuario.Usuario;

import java.util.Date;
import java.util.List;
@Getter
@Setter
public class SolicitudInputDTO {
    Long idHecho;
    String descripcion;
    String solicitante;
    String adminNombreCompleto;
    Long idUsuarioAdmin;
    TipoEstado estado;

    public SolicitudInputDTO(Long idHecho, String descripcion, String solicitante, String adminNombreCompleto, Long idUsuarioAdmin) {
        this.idHecho = idHecho;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.adminNombreCompleto = adminNombreCompleto;
        this.estado = TipoEstado.PENDIENTE;
        this.idUsuarioAdmin = idUsuarioAdmin;
    }

}
