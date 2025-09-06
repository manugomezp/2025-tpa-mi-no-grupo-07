package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "contenidomultimedia")
public class ContenidoMultimedia {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    Long id;

    @Column(name = "ruta", nullable = false)
    String ruta;

    @Enumerated
    TipoMultimedia tipo;
}
