package EPF;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class ObjetosPerdidosTest {
    @Test void registroYEntrega() {
        ObjetosPerdidos control = new ObjetosPerdidos();
        assertEquals("Descripción vacía", control.registrar(""));
        assertEquals("Registrado", control.registrar("llaves"));
        assertEquals("Ya registrado", control.registrar("llaves"));
        assertEquals("Entregado", control.entregar("llaves"));
        assertEquals("No encontrado", control.entregar("llaves"));
    }
}
