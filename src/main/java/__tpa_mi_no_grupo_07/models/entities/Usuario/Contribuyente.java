<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Usuario/Contribuyente.java
package ar.edu.utn.frba.dds.models.entities.Usuario;
========
package __tpa_mi_no_grupo_07.models.entities.Usuario;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Usuario/Contribuyente.java

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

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
    public Integer edad() {
        if (fechaNacimiento == null) {
            return null;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
}
