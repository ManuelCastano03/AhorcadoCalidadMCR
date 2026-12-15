package ahorcado;

import static org.junit.Assert.*;

import org.junit.Test;

public class HU7Test {

    @Test
    public void elMarcadorMuestraLasVictoriasDeCadaJugador() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);
        assertEquals("Ana 0 - 0 Luis", competicion.getMarcador());
        competicion.registrarResultado(true);  // gana Luis
        assertEquals("Ana 0 - 1 Luis", competicion.getMarcador());
    }

    @Test
    public void elGanadorEsElQueTieneMasVictorias() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);
        for (int i = 0; i < 5; i++) {
            competicion.registrarResultado(true);
        }
        // Siempre gana el que adivina: Luis gana 3-2
        assertEquals("Ana 2 - 3 Luis", competicion.getMarcador());
        assertEquals(luis, competicion.getGanador());
    }
}
