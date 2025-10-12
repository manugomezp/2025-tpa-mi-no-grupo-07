package org.GestoDeUsuarios.models.repositories;

import org.GestoDeUsuarios.models.entities.Permiso;
import org.GestoDeUsuarios.models.entities.Rol;
import org.GestoDeUsuarios.models.entities.Usuario;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuariosRepository {
    private List<Usuario> usuarios;

    public UsuariosRepository() {
        this.usuarios = new ArrayList<>();
        this.cargarUsuarios();
    }

    private void cargarUsuarios() {
        var encoder = new BCryptPasswordEncoder();
        var usuario1 = new Usuario();
        usuario1.setNombre("Jose");
        usuario1.setNombreDeUsuario("admin");
        usuario1.setContrasenia(encoder.encode("1234"));
        usuario1.setRol(Rol.ADMIN);

    }

    public void save(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    public List<Usuario> getUsuarios() {
        return this.usuarios;
    }

    public Optional<Usuario> findByNombreDeUsuario(String nombreDeUsuario) {
        return this.usuarios.stream().filter(usuario -> usuario.getNombreDeUsuario().equals(nombreDeUsuario)).findFirst();
    }
}