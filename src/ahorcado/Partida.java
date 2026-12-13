package ahorcado;

public class Partida {

    private String palabra;
    private char[] letras;

    public Partida(String palabra) {
        this.palabra = palabra.toLowerCase();
        letras = new char[palabra.length()];
        for (int i = 0; i < letras.length; i++) {
            letras[i] = '_';
        }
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
}
