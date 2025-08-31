package org.Agregador.models.entities.Coleccion;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
public class Fuente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private TipoFuente tipoFuente;
    private String ruta;
    private String nombre;
    private Long idInterno;
    private Long idExterno;

    public Fuente(TipoFuente tipoFuente, String ruta){
        this.tipoFuente = tipoFuente;
        this.ruta = ruta;
    }

    public Fuente(TipoFuente tipoFuente, Long idExterno){
        this.tipoFuente = tipoFuente;
        this.idExterno = idExterno;
    }
    public Fuente(TipoFuente tipoFuente){
        this.tipoFuente = tipoFuente;
    }
}
