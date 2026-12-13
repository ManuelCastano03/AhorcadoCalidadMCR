package ahorcado;

import static org.junit.Assert.*;

import org.junit.Test;

public class HU1Test {

    @Test
    public void elDiccionarioDevuelveUnaPalabra() {
        Diccionario diccionario = new Diccionario();
        String palabra = diccionario.elegirPalabra();
        assertNotNull(palabra);
        assertTrue(palabra.length() > 0);
    }

    @Test
    public void laPalabraSeMuestraConUnGuionPorLetra() {
        Partida partida = new Partida("casa");
        assertEquals("_ _ _ _", partida.getPalabraOculta());
        assertEquals(4, partida.getNumeroLetras());
    }
}
