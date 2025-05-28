package __tpa_mi_no_grupo_07.test.DetectorSpam;
import __tpa_mi_no_grupo_07.DetectorSpam.DetectorSpam;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DetectorDeSpamLocalTest {

    @Test
    public void mensajeRepetidoEsDetectadoComoSpam() {
        DetectorSpam detector = new DetectorSpam();

        String mensaje = "Incendio en la fábrica de plásticos zona sur";

        boolean primerIntento = detector.esSpam(mensaje);
        boolean segundoIntento = detector.esSpam(mensaje);

        assertFalse(primerIntento, "El primer mensaje no debería ser spam");
        assertTrue(segundoIntento, "El segundo mensaje repetido debería ser detectado como spam");
    }
}
