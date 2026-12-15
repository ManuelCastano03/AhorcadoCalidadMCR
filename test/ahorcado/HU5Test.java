package ahorcado;

import static org.junit.Assert.*;

import org.junit.Test;

public class HU5Test {

    @Test
    public void siElQueAdivinaAciertaGanaEl() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);
        // En la primera partida adivina Luis
        assertEquals(luis, competicion.registrarResultado(true));
        assertEquals(1, luis.getVictorias());
    }

    @Test
    public void siElQueAdivinaFallaGanaElQuePusoLaPalabra() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);
        // En la primera partida pone la palabra Ana
        assertEquals(ana, competicion.registrarResultado(false));
        assertEquals(1, ana.getVictorias());
    }

    @Test
    public void terminaCuandoAlguienLlegaATresVictorias() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);
        // Ana gana las tres primeras partidas
        competicion.registrarResultado(false); // propone Ana, Luis falla
        assertFalse(competicion.haTerminado());
        competicion.registrarResultado(true);  // adivina Ana y acierta
        assertFalse(competicion.haTerminado());
        competicion.registrarResultado(false); // propone Ana, Luis falla
        assertTrue(competicion.haTerminado());
        assertEquals(3, competicion.getPartidasJugadas());
    }

    @Test
    public void nuncaSeJueganMasDeCincoPartidas() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion competicion = new Competicion(ana, luis);
        // Siempre acierta el que adivina: 1-0, 1-1, 2-1, 2-2, 3-2
        for (int i = 0; i < 5; i++) {
            assertFalse(competicion.haTerminado());
            competicion.registrarResultado(true);
        }
        assertTrue(competicion.haTerminado());
        assertEquals(5, competicion.getPartidasJugadas());
    }
}
