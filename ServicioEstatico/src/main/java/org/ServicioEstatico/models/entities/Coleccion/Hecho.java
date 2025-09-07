package org.ServicioEstatico.models.entities.Coleccion;


<<<<<<< HEAD:ServicioEstatico/src/main/java/__tpa_mi_no_grupo_07/models/entities/Coleccion/Hecho.java
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import jakarta.annotation.Generated;
=======
import org.ServicioEstatico.models.entities.Fuentes.Fuente;
>>>>>>> 2523ca7671089e66e2a88ab1be4587c95702a163:ServicioEstatico/src/main/java/org/ServicioEstatico/models/entities/Coleccion/Hecho.java
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
<<<<<<< HEAD:ServicioEstatico/src/main/java/__tpa_mi_no_grupo_07/models/entities/Coleccion/Hecho.java
import jakarta.persistence.OneToOne;
=======
>>>>>>> 2523ca7671089e66e2a88ab1be4587c95702a163:ServicioEstatico/src/main/java/org/ServicioEstatico/models/entities/Coleccion/Hecho.java
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "hecho")
public class Hecho {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "descripcion", nullable = true, length = 1000)
    private String descripcion;

    @Embedded
    private Categoria categoria;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "hecho_contenidos_multimedia", joinColumns = @JoinColumn(name = "hecho_id"))
    private List<ContenidoMultimedia> contenidosMultimedia = new ArrayList<>();
    
    @Column(name = "fecha_del_hecho")
    private LocalDateTime fechaDelHecho;

    @Column(name = "fecha_de_carga")
    private LocalDateTime fechaDeCarga;

    @Column(name = "fecha_de_actualizacion", nullable = true)
    private LocalDateTime fechaActualizacion;


    @ManyToOne
    @JoinColumn(name = "fuente_id")
    private Fuente fuente; // En lugar del atributo tipoFuente
    //private TipoFuente tipoFuente;
    @Embedded
    private Ubicacion ubicacion;

    @Enumerated(EnumType.STRING)
    private TipoOrigen origen;

    @Column(name = "eliminado_flag")
    private Boolean eliminado ;

    @Column(name = "procesado_flag")
    private Boolean procesado;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "hecho_id")
    private List<Etiqueta> etiqueta;
    
    

    
    //private Fuente fuente;


    public Hecho(Long id, String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDateTime fechaDelHecho, LocalDateTime fechaDeCarga, Fuente fuente) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
       // this.tipoFuente = tipoFuente;
        this.fuente = fuente;
        this.fechaDeCarga = fechaDeCarga;
        this.origen = origen; 
        this.etiqueta = new ArrayList<>();
        this.fechaActualizacion = fechaDeCarga;
        this.eliminado = false;
        this.procesado = false;
    }
    public Hecho(Long id, String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDateTime fechaDelHecho) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = origen; 
        this.etiqueta = new ArrayList<>();
        this.fechaActualizacion = fechaDeCarga;
        this.eliminado = false;
        this.procesado = false;
    }
    public Hecho( String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDateTime fechaDelHecho, Fuente fuente) {
        this.id = null;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = origen;
        this.etiqueta = new ArrayList<>();
        this.fechaActualizacion = fechaDeCarga;
        this.fuente = fuente;
        this.eliminado = false;

    }
    public Hecho(String titulo, String descripcion, Fuente fuente){
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.fuente = fuente;
        this.eliminado = false;
    }

   // public TipoFuente getTipoFuente(){
   //    return this.fuente.getTipo();
   // };


//    public Boolean getEliminado(){return eliminado;}
//    public double getLatitud(){return ubicacion.getLatitud();}
//    public double getLongitud(){return ubicacion.getLongitud();}
//    public Long getCategoriaId(){return categoria.getId();}



}
