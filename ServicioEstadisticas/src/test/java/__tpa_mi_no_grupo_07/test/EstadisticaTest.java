package __tpa_mi_no_grupo_07.test;

import org.ServicioEstadisticas.services.IEstadisticaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class EstadisticaTest {
    @Autowired
    IEstadisticaService estadisticaService;

    @Test
    void obtenerCategoriaConMasHechos(){
        CategoriaDTO categoriaDTO = estadisticaService.obtenerCategoriaConMasHechos();
        assertNotNull(categoriaDTO);
        assertNotNull(categoriaDTO.getNombre());
        assertFalse(categoriaDTO.getNombre().isEmpty());
    }

    @Test
    void obtenerProvinciaConMasHechosPorColeccion(){
        ProvinciaDTO provinciaDTO = estadisticaService.obtenerProvinciaConMasHechos(1L);
        assertNotNull(provinciaDTO);
        assertNotNull(provinciaDTO.getProvincia());
        assertFalse(provinciaDTO.getProvincia().isEmpty());
    }

    @Test
    void obtenerProvinciaConMasHechosPorCategoria(){
        ProvinciaDTO provinciaDTO = estadisticaService.obtenerProvinciaConMasHechosPorCategoria("SALUD");
        assertNotNull(provinciaDTO);
        assertNotNull(provinciaDTO.getProvincia());
        assertFalse(provinciaDTO.getProvincia().isEmpty());
    }

    @Test
    void obtenerHoraConMasHechosPorCategoria(){
        Integer hora = estadisticaService.obtenerHoraConMasHechosPorCategoria("SALUD");
        assertNotNull(hora);
        assertTrue(hora >= 0 && hora <= 23);
    }


}
