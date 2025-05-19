package __tpa_mi_no_grupo_07.models.entities.Usuario;

import lombok.Getter;
import lombok.Setter;
import java.util.Date;

public class Usuario {
    @Getter
    @Setter
    Long id;
    @Getter
    String nombreUsuario;
    String contrasenia;
    Date fechaDeIngreso;
}
