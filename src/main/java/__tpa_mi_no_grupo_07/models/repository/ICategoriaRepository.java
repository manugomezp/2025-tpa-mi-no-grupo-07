package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Coleccion;

import java.util.List;

public interface ICategoriaRepository {
        public void guardar(Categoria categoria);
        public void borrar(Categoria categoriaq);
        public List<Categoria> buscarATodos();
        public Categoria buscarID(Long id);
        public Categoria buscarTipo(String tipo);
}
