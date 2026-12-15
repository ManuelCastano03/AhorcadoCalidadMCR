package ahorcado;

public class Main {

    public static void main(String[] args) {
        Consola consola = new Consola();

        consola.mostrar("=== JUEGO DEL AHORCADO ===");
        consola.mostrar("1. Jugar contra la maquina");
        consola.mostrar("2. Dos jugadores (al mejor de cinco)");
        int opcion = consola.leerOpcion();

        if (opcion == 1) {
            jugarContraMaquina(consola);
        } else {
            jugarDosJugadores(consola);
        }
    }

    // Modo de la v1.0: la maquina elige la palabra
    private static void jugarContraMaquina(Consola consola) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());

        boolean ganada = jugarPartida(partida, consola);

        if (ganada) {
            consola.mostrar("Enhorabuena, has ganado! Has adivinado la palabra.");
        } else {
            consola.mostrar("Has perdido. La palabra era: " + partida.getPalabra());
        }
    }

    // Modo de dos jugadores al mejor de cinco partidas
    private static void jugarDosJugadores(Consola consola) {
        Jugador jugador1 = new Jugador(consola.leerNombre(1));
        Jugador jugador2 = new Jugador(consola.leerNombre(2));
        Competicion competicion = new Competicion(jugador1, jugador2);

        while (!competicion.haTerminado()) {
            Jugador proponente = competicion.getProponente();
            Jugador adivinador = competicion.getAdivinador();

            consola.mostrar("");
            consola.mostrar("--- Partida " + (competicion.getPartidasJugadas() + 1) + " ---");
            consola.mostrar(proponente.getNombre() + " pone la palabra y " + adivinador.getNombre() + " adivina.");

            String palabra = consola.leerPalabraSecreta(proponente.getNombre());
            Partida partida = new Partida(palabra);
            consola.mostrar("Turno de " + adivinador.getNombre() + ".");

            boolean acierta = jugarPartida(partida, consola);
            if (!acierta) {
                consola.mostrar("La palabra era: " + partida.getPalabra());
            }

            Jugador ganador = competicion.registrarResultado(acierta);
            consola.mostrar("Gana la partida " + ganador.getNombre() + ".");
            consola.mostrar("Marcador: " + competicion.getMarcador());
        }

        consola.mostrar("");
        consola.mostrar("Fin de la competicion.");
        consola.mostrar("Resultado final: " + competicion.getMarcador());
        consola.mostrar("El ganador es " + competicion.getGanador().getNombre() + ". Enhorabuena!");
    }

    // Juega una partida completa. Devuelve true si se adivina la palabra.
    private static boolean jugarPartida(Partida partida, Consola consola) {
        DibujoAhorcado dibujo = new DibujoAhorcado();

        consola.mostrar("La palabra tiene " + partida.getNumeroLetras() + " letras:");

        while (!partida.haGanado() && !partida.haPerdido()) {
            consola.mostrar("");
            consola.mostrar(dibujo.dibujar(partida.getFallos()));
            consola.mostrar(partida.getPalabraOculta());
            consola.mostrar("Intentos restantes: " + partida.getIntentosRestantes());
            char letra = consola.leerLetra();

            if (partida.estaRepetida(letra)) {
                consola.mostrar("Ya habias dicho la letra " + letra + ". No cuenta como fallo.");
            } else if (partida.probarLetra(letra)) {
                consola.mostrar("Bien, la letra " + letra + " esta en la palabra.");
            } else {
                consola.mostrar("La letra " + letra + " no esta.");
            }
        }

        consola.mostrar("");
        consola.mostrar(dibujo.dibujar(partida.getFallos()));
        consola.mostrar(partida.getPalabraOculta());
        return partida.haGanado();
    }
}
