package ahorcado;

import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;

import org.junit.Test;

public class HU2Test {

    @Test
    public void laLetraSeDescubreEnTodasSusPosiciones() {
        Partida partida = new Partida("casa");
        assertTrue(partida.probarLetra('a'));
        assertEquals("_ a _ a", partida.getPalabraOculta());
    }

    @Test
    public void lasMayusculasTambienValen() {
        Partida partida = new Partida("casa");
        assertTrue(partida.probarLetra('C'));
        assertEquals("c _ _ _", partida.getPalabraOculta());
    }

    @Test
    public void unaLetraQueNoEstaNoDescubreNada() {
        Partida partida = new Partida("casa");
        assertFalse(partida.probarLetra('z'));
        assertEquals("_ _ _ _", partida.getPalabraOculta());
    }

    @Test
    public void laConsolaRechazaNumerosVariasLetrasYTextoVacio() {
        // El usuario escribe: 5, ab, (nada) y por ultimo A
        String entrada = "5\nab\n\nA\n";
        System.setIn(new ByteArrayInputStream(entrada.getBytes()));
        Consola consola = new Consola();
        assertEquals('a', consola.leerLetra());
    }
}
