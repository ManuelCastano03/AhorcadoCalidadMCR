package ahorcado;

import static org.junit.Assert.*;

import org.junit.Test;

public class HU3Test {

    @Test
    public void cadaLetraQueNoEstaSumaUnFallo() {
        Partida partida = new Partida("casa");
        partida.probarLetra('x');
        partida.probarLetra('z');
        assertEquals(2, partida.getFallos());
        assertEquals(4, partida.getIntentosRestantes());
    }

    @Test
    public void acertarNoSumaFallo() {
        Partida partida = new Partida("casa");
        partida.probarLetra('a');
        assertEquals(0, partida.getFallos());
    }

    @Test
    public void elDibujoCambiaConLosFallos() {
        DibujoAhorcado dibujo = new DibujoAhorcado();
        assertFalse(dibujo.dibujar(0).contains("O"));
        assertTrue(dibujo.dibujar(1).contains("O"));
        assertTrue(dibujo.dibujar(6).contains("/|\\"));
        assertTrue(dibujo.dibujar(6).contains("/ \\"));
    }
}
