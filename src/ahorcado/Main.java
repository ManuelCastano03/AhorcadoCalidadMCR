package ahorcado;

public class Main {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("La palabra tiene " + partida.getNumeroLetras() + " letras:");
        System.out.println(partida.getPalabraOculta());
    }
}
