package ahorcado;

import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;

import org.junit.Test;

public class HU6Test {

    @Test
    public void losRolesSeAlternanEnCadaPartida() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);

        assertEquals(ana, competicion.getProponente());
        assertEquals(luis, competicion.getAdivinador());

        competicion.siguientePartida();
        assertEquals(luis, competicion.getProponente());
        assertEquals(ana, competicion.getAdivinador());
    }

    @Test
    public void laPalabraSecretaSoloAceptaLetras() {
        // Escribe: a (muy corta), ca5a (con numero) y por ultimo Casa
        String entrada = "a\nca5a\nCasa\n";
        System.setIn(new ByteArrayInputStream(entrada.getBytes()));
        Consola consola = new Consola();
        assertEquals("casa", consola.leerPalabraSecreta("Ana"));
    }

    @Test
    public void elNombreNoPuedeEstarVacio() {
        String entrada = "\nPepe\n";
        System.setIn(new ByteArrayInputStream(entrada.getBytes()));
        Consola consola = new Consola();
        assertEquals("Pepe", consola.leerNombre(1));
    }
}
