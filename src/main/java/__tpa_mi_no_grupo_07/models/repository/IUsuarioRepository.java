package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Usuario.Usuario;
import java.util.List;

public interface IUsuarioRepository {

  public void guardar(Usuario usuario);
  public void borrar(Usuario usuario);
  public List<Usuario> buscarATodos();
  public Usuario buscarID(Long id);
}
