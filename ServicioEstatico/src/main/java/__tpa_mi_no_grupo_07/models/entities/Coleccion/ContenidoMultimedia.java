package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Embeddable
public class ContenidoMultimedia {

    @Column(name = "ruta", nullable = false)
    String ruta;

    @Enumerated(EnumType.STRING)
    TipoMultimedia tipo;
}
