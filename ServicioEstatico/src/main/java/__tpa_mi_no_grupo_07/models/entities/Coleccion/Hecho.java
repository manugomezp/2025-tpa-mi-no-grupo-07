package __tpa_mi_no_grupo_07.models.entities.Coleccion;


import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @OneToMany
    @JoinColumn(name = "hecho_id")
    private List<ContenidoMultimedia> contenidosMultimedia;
    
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
    @OneToOne
    private Ubicacion ubicacion;

    @Enumerated
    private TipoOrigen origen;

    @Column(name = "eliminado_flag")
    private Boolean eliminado ;

    @Column(name = "procesado_flag")
    private Boolean procesado;

    @OneToMany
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
