package ahorcado;

import static org.junit.Assert.*;

import org.junit.Test;

public class HU4Test {

    @Test
    public void seGanaAlCompletarLaPalabra() {
        Partida partida = new Partida("casa");
        partida.probarLetra('c');
        partida.probarLetra('a');
        assertFalse(partida.haGanado());
        partida.probarLetra('s');
        assertTrue(partida.haGanado());
        assertFalse(partida.haPerdido());
    }

    @Test
    public void sePierdeConSeisFallos() {
        Partida partida = new Partida("casa");
        String letras = "xyzwqv";
        for (int i = 0; i < letras.length(); i++) {
            partida.probarLetra(letras.charAt(i));
        }
        assertTrue(partida.haPerdido());
        assertFalse(partida.haGanado());
        assertEquals("casa", partida.getPalabra());
    }

    @Test
    public void conCincoFallosTodaviaNoSePierde() {
        Partida partida = new Partida("casa");
        String letras = "xyzwq";
        for (int i = 0; i < letras.length(); i++) {
            partida.probarLetra(letras.charAt(i));
        }
        assertFalse(partida.haPerdido());
    }
}
