package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Usuario.Usuario;
import __tpa_mi_no_grupo_07.models.repository.IUsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Repository;



@Repository
public class UsuarioRepository implements IUsuarioRepository {
  private List<Usuario> usuarios;

  public UsuarioRepository(){
    this.usuarios = new ArrayList<>();
  }

  @Override
  public void guardar(Usuario usuario) {
    usuario.setId((long) this.usuarios.size());
    this.usuarios.add(usuario);
  }

  @Override
  public void borrar(Usuario usuario) {
    this.usuarios.remove(usuario);
  }

  @Override
  public List<Usuario> buscarATodos() {
    return this.usuarios;
  }

  @Override
  public Usuario buscarID(Long id) {
    return usuarios.stream().filter(u -> Objects.equals(u.getId(), id))
        .findFirst()
        .orElse(null);
  }
}
