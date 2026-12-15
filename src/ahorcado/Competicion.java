package ahorcado;

public class Competicion {

    private Jugador[] jugadores = new Jugador[2];
    private int partidasJugadas;

    public Competicion(Jugador jugador1, Jugador jugador2) {
        jugadores[0] = jugador1;
        jugadores[1] = jugador2;
        partidasJugadas = 0;
    }

    // En las partidas 1, 3 y 5 pone la palabra el jugador 1,
    // y en las partidas 2 y 4 el jugador 2
    public Jugador getProponente() {
        return jugadores[partidasJugadas % 2];
    }

    // El que adivina es el otro jugador
    public Jugador getAdivinador() {
        return jugadores[(partidasJugadas + 1) % 2];
    }

    // Pasa a la siguiente partida y se cambian los papeles
    public void siguientePartida() {
        partidasJugadas++;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }
}
