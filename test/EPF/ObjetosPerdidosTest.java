package EPF;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObjetosPerdidosTest {
    private final ObjetosPerdidos control = new ObjetosPerdidos();

    @Test void rechazaTextoVacio() {
        assertEquals("Descripción vacía", control.registrar(""));
        assertEquals("Descripción vacía", control.registrar("   "));
    }

    @Test void evitaDuplicados() {
        assertEquals("Registrado", control.registrar("laptop blanca"));
        assertEquals("Ya registrado", control.registrar("laptop blanca"));
    }

    @Test void buscaDescripcionCompleta() {
        control.registrar("laptop blanca");
        assertEquals("Encontrado", control.buscar("laptop blanca"));
        assertEquals("No encontrado", control.buscar("laptop"));
    }

    @Test void entregaSoloElObjetoElegido() {
        control.registrar("laptop blanca");
        control.registrar("celular rojo");
        assertEquals("Entregado", control.entregar("laptop blanca"));
        assertEquals("No encontrado", control.buscar("laptop blanca"));
        assertEquals("Encontrado", control.buscar("celular rojo"));
    }

    @Test void evitaDobleEntrega() {
        control.registrar("celular rojo");
        control.entregar("celular rojo");
        assertEquals("No encontrado", control.entregar("celular rojo"));
    }
}
