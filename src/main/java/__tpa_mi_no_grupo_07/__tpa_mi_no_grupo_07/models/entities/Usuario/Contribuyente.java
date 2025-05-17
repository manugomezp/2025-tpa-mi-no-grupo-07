package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.entities.Usuario;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Contribuyente {

    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private Usuario usuario;


    public Contribuyente(String nombre) {
        this.nombre = nombre; //Unicamente el nombre es el campo obligatorio
    }

}
