package __tpa_mi_no_grupo_07.models.dtos.input;

import lombok.Data;

@Data
public class SolicitudEliminacionIntputDTO {
  private Integer hecho_id;
  private String descripcion;
  private Long id_solicitante;
}