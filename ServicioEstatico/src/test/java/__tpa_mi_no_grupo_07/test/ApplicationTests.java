package __tpa_mi_no_grupo_07.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import __tpa_mi_no_grupo_07.Application;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.*;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.models.repository.impl.HechoRepository;
import __tpa_mi_no_grupo_07.services.impl.FuenteService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Application.class)
class ApplicationTests {

    @Autowired
    private FuenteService fuenteService;

    @Autowired
    private IHechoRepository hechoRepository;

    @Test
    void contextLoads() {
        assertNotNull(fuenteService);
        assertNotNull(hechoRepository);
    }

    @Test
    void testImportarHechosDeFuente() {
        // Crear una fuente de prueba
        fuenteService.cargarFuente("Fuente de Prueba", "F:/Usuario/UTN/3er año/DDS/TP/2025-tpa-mi-no-grupo-07/ServicioEstatico/ArchivosFuentesEstaticas/test_estatica.csv");

        // Verificar resultados
        assertNotNull(hechoRepository.findAll());
        assertFalse(hechoRepository.findAll().isEmpty());
    }
}
