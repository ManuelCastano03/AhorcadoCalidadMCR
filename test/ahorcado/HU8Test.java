package ahorcado;

import static org.junit.Assert.*;

import org.junit.Test;

public class HU8Test {

    @Test
    public void repetirUnaLetraFalladaNoSumaOtroFallo() {
        Partida partida = new Partida("casa");
        partida.probarLetra('x');
        partida.probarLetra('x');
        assertEquals(1, partida.getFallos());
    }

    @Test
    public void laMayusculaCuentaComoLaMismaLetra() {
        Partida partida = new Partida("casa");
        partida.probarLetra('x');
        assertTrue(partida.estaRepetida('X'));
        partida.probarLetra('X');
        assertEquals(1, partida.getFallos());
    }

    @Test
    public void repetirUnaLetraAcertadaNoSumaFallo() {
        Partida partida = new Partida("casa");
        partida.probarLetra('a');
        partida.probarLetra('a');
        assertEquals(0, partida.getFallos());
        assertEquals("_ a _ a", partida.getPalabraOculta());
    }

    @Test
    public void unaLetraNuevaNoEstaRepetida() {
        Partida partida = new Partida("casa");
        assertFalse(partida.estaRepetida('c'));
    }
}
