package ahorcado;

public class Main {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());
        Consola consola = new Consola();
        DibujoAhorcado dibujo = new DibujoAhorcado();

        consola.mostrar("=== JUEGO DEL AHORCADO ===");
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

        if (partida.haGanado()) {
            consola.mostrar("Enhorabuena, has ganado! Has adivinado la palabra.");
        } else {
            consola.mostrar("Has perdido. La palabra era: " + partida.getPalabra());
        }
    }
}
