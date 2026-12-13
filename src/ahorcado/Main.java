package ahorcado;

public class Main {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());
        Consola consola = new Consola();
        DibujoAhorcado dibujo = new DibujoAhorcado();

        consola.mostrar("=== JUEGO DEL AHORCADO ===");
        consola.mostrar("La palabra tiene " + partida.getNumeroLetras() + " letras:");

        while (partida.quedanLetras() && partida.getFallos() < Partida.MAX_FALLOS) {
            consola.mostrar("");
            consola.mostrar(dibujo.dibujar(partida.getFallos()));
            consola.mostrar(partida.getPalabraOculta());
            consola.mostrar("Intentos restantes: " + partida.getIntentosRestantes());
            char letra = consola.leerLetra();

            if (partida.probarLetra(letra)) {
                consola.mostrar("Bien, la letra " + letra + " esta en la palabra.");
            } else {
                consola.mostrar("La letra " + letra + " no esta.");
            }
        }

        consola.mostrar("");
        consola.mostrar(dibujo.dibujar(partida.getFallos()));
        consola.mostrar(partida.getPalabraOculta());
    }
}
