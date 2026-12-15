package ahorcado;

public class Partida {

    public static final int MAX_FALLOS = 6;

    private String palabra;
    private char[] letras;
    private int fallos;
    private String letrasUsadas;

    public Partida(String palabra) {
        this.palabra = palabra.toLowerCase();
        letras = new char[palabra.length()];
        for (int i = 0; i < letras.length; i++) {
            letras[i] = '_';
        }
        fallos = 0;
        letrasUsadas = "";
    }

    // Devuelve la palabra con guiones, por ejemplo: _ _ _ _
    public String getPalabraOculta() {
        String texto = "";
        for (int i = 0; i < letras.length; i++) {
            texto = texto + letras[i] + " ";
        }
        return texto.trim();
    }

    public int getNumeroLetras() {
        return palabra.length();
    }

    // Devuelve true si la letra ya se habia dicho antes
    public boolean estaRepetida(char letra) {
        letra = Character.toLowerCase(letra);
        return letrasUsadas.indexOf(letra) >= 0;
    }

    // Descubre la letra en todas sus posiciones.
    // Si la letra no esta, suma un fallo.
    // Si la letra ya se habia dicho, no hace nada.
    // Devuelve true si la letra esta en la palabra.
    public boolean probarLetra(char letra) {
        letra = Character.toLowerCase(letra);
        if (estaRepetida(letra)) {
            return palabra.indexOf(letra) >= 0;
        }
        letrasUsadas = letrasUsadas + letra;
        boolean acierto = false;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                letras[i] = letra;
                acierto = true;
            }
        }
        if (!acierto) {
            fallos++;
        }
        return acierto;
    }

    // Devuelve true si quedan letras por descubrir
    public boolean quedanLetras() {
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == '_') {
                return true;
            }
        }
        return false;
    }

    public int getFallos() {
        return fallos;
    }

    public int getIntentosRestantes() {
        return MAX_FALLOS - fallos;
    }

    public String getPalabra() {
        return palabra;
    }

    // Se gana cuando no quedan letras por descubrir
    public boolean haGanado() {
        return !quedanLetras();
    }

    // Se pierde al llegar al maximo de fallos
    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }
}
