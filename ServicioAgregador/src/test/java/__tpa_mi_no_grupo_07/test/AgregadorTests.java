package __tpa_mi_no_grupo_07.test;

import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.impl.CategoriaRepository;
import org.Agregador.models.repository.impl.ColeccionesRepository;
import org.Agregador.models.repository.impl.HechoRepository;
import org.Agregador.services.impl.AgregadorService;
import org.junit.jupiter.api.Test;

public class AgregadorTests {
    IColeccionesRepository coleccionesRepository = new ColeccionesRepository();
    ICategoriaRepository categoriaRepository = new CategoriaRepository();
    NormalizadorStrings normalizador = new NormalizadorStrings();
    IHechoRepository hechoRepository = new HechoRepository();
    AgregadorService agregador = new AgregadorService( hechoRepository, coleccionesRepository,
             categoriaRepository,  normalizador);

    @Test
    void refrescarColecciones(){
        // TODO
    }


}
