package ar.edu.utn.frba.dds.SolicitudDeEliminacion;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

public class Estado {
    TipoEstado estadoActual;
    LocalDate fechaSeteo;

    public Estado() {
        this.fechaSeteo = LocalDate.now();
        this.estadoActual = TipoEstado.PENDIENTE;
    }
}
