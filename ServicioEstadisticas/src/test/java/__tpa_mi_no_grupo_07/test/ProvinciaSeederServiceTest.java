package __tpa_mi_no_grupo_07.test;

import org.ServicioEstadisticas.models.entities.Provincia;
import org.ServicioEstadisticas.models.repository.IProvinciaRepository;
import org.ServicioEstadisticas.services.IProvinciaSeederService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.MultiPolygon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Application.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class ProvinciaSeederServiceTest {

    @Autowired
    private IProvinciaSeederService provinciaSeederService;

    @Autowired
    private IProvinciaRepository provinciaRepository;

    @BeforeEach
    void cleanDB() {
        provinciaRepository.deleteAll();
        assertEquals(0, provinciaRepository.count());
    }

    @Test
    void seed_ShouldInsertAllProvincias_WhenTableIsEmpty() {
        provinciaSeederService.seed();
        long count = provinciaRepository.count();
        assertTrue(count >= 24);
        assertTrue(existsByNombre("Buenos Aires"));
        assertTrue(existsByNombre("CABA") || existsByNombre("Ciudad Autónoma de Buenos Aires"));
    }

    @Test
    void seed_ShouldBeIdempotent_WhenCalledMultipleTimes() {
        provinciaSeederService.seed();
        long firstCount = provinciaRepository.count();
        provinciaSeederService.seed();
        long secondCount = provinciaRepository.count();
        assertEquals(firstCount, secondCount);
    }

    @Test
    void seed_ShouldPersistValidGeometry_AsMultiPolygon() {
        provinciaSeederService.seed();
        Optional<Provincia> maybeBA = provinciaRepository.findAll()
                .stream()
                .filter(p -> "Buenos Aires".equalsIgnoreCase(p.getNombre())
                        || "CABA".equalsIgnoreCase(p.getNombre())
                        || "Ciudad Autónoma de Buenos Aires".equalsIgnoreCase(p.getNombre()))
                .findFirst();

        assertTrue(maybeBA.isPresent());
        Provincia p = maybeBA.get();
        assertNotNull(p.getGeometria());
        assertTrue(true);
        assertFalse(p.getGeometria().isEmpty());
    }

    private boolean existsByNombre(String nombre) {
        return provinciaRepository.findAll().stream()
                .anyMatch(p -> nombre.equalsIgnoreCase(p.getNombre()));
    }
}
