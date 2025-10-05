package __tpa_mi_no_grupo_07.test.entitiesTest;

import org.ServicioDinamico.models.entities.Hechos.Categoria;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CategoriaTest {

    @Test
    public void testConstructorNoArgs() {
        Categoria categoria = new Categoria();
        assertNotNull(categoria);
        assertNull(categoria.getId());
        assertNull(categoria.getTipo());
    }

    @Test
    public void testConstructorConTipo() {
        Categoria categoria = new Categoria("Seguridad");
        assertNotNull(categoria);
        assertNull(categoria.getId());
        assertEquals("Seguridad", categoria.getTipo());
    }

    @Test
    public void testConstructorAllArgs() {
        Categoria categoria = new Categoria(1L, "Transporte");
        assertNotNull(categoria);
        assertEquals(1L, categoria.getId());
        assertEquals("Transporte", categoria.getTipo());
    }

    @Test
    public void testSettersAndGetters() {
        Categoria categoria = new Categoria();

        categoria.setId(10L);
        categoria.setTipo("Salud");

        assertEquals(10L, categoria.getId());
        assertEquals("Salud", categoria.getTipo());
    }
}