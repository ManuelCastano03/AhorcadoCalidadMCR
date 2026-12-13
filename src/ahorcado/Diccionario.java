package ahorcado;

import java.util.Random;

public class Diccionario {

    private String[] palabras = {"ordenador", "programa", "teclado", "pantalla", "variable",
        "metodo", "objeto", "clase", "huelva", "calidad", "medicion", "proceso",
        "software", "estimacion", "defecto"};

    private Random random = new Random();

    // Devuelve una palabra al azar de la lista
    public String elegirPalabra() {
        int posicion = random.nextInt(palabras.length);
        return palabras[posicion];
    }
}
