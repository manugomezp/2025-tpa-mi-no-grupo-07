package __tpa_mi_no_grupo_07.models.dtos.output;

import lombok.Data;

@Data
public class SolicitudEliminacionOutputDTO {
  private Integer hecho_id;
  private String hecho_titulo;
  private String descripcion;
  private String solicitante;
  private String estado;
}