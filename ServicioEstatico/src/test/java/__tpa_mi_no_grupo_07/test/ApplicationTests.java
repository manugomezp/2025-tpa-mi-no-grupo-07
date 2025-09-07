package __tpa_mi_no_grupo_07.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import org.ServicioEstatico.Application;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.*;
<<<<<<< HEAD
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
=======
import org.ServicioEstatico.models.repository.IHechoRepository;
>>>>>>> 2523ca7671089e66e2a88ab1be4587c95702a163
import __tpa_mi_no_grupo_07.models.repository.impl.HechoRepository;
import org.ServicioEstatico.services.impl.FuenteService;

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
        fuenteService.cargarFuente("Fuente de Prueba", "F:/DdS/2025-tpa-mi-no-grupo-07/ServicioEstatico/ArchivosFuentesEstaticas/test_estatica.csv");

        // Verificar resultados
        assertNotNull(hechoRepository.findAll());
        assertFalse(hechoRepository.findAll().isEmpty());
    }
}
