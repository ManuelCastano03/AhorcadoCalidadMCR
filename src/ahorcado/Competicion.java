package ahorcado;

public class Competicion {

    public static final int VICTORIAS_PARA_GANAR = 3;
    public static final int MAX_PARTIDAS = 5;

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

    // Apunta quien gana la partida y pasa a la siguiente.
    // Si el que adivina acierta la palabra, gana el. Si no, gana el que la puso.
    // Devuelve el jugador que ha ganado la partida.
    public Jugador registrarResultado(boolean acierta) {
        Jugador ganador;
        if (acierta) {
            ganador = getAdivinador();
        } else {
            ganador = getProponente();
        }
        ganador.sumarVictoria();
        siguientePartida();
        return ganador;
    }

    // La competicion termina cuando alguien llega a 3 victorias
    // o cuando ya se han jugado las 5 partidas
    public boolean haTerminado() {
        if (jugadores[0].getVictorias() >= VICTORIAS_PARA_GANAR) {
            return true;
        }
        if (jugadores[1].getVictorias() >= VICTORIAS_PARA_GANAR) {
            return true;
        }
        return partidasJugadas >= MAX_PARTIDAS;
    }

    // Devuelve el marcador, por ejemplo: Ana 2 - 1 Luis
    public String getMarcador() {
        return jugadores[0].getNombre() + " " + jugadores[0].getVictorias()
                + " - " + jugadores[1].getVictorias() + " " + jugadores[1].getNombre();
    }

    // Devuelve el jugador con mas victorias
    public Jugador getGanador() {
        if (jugadores[0].getVictorias() > jugadores[1].getVictorias()) {
            return jugadores[0];
        }
        return jugadores[1];
    }
}
