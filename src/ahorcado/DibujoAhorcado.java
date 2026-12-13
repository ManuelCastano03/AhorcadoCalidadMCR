package ahorcado;

public class DibujoAhorcado {

    // Devuelve el dibujo del ahorcado segun el numero de fallos (de 0 a 6)
    public String dibujar(int fallos) {
        String cabeza = " ";
        String brazoIzq = " ";
        String cuerpo = " ";
        String brazoDer = " ";
        String piernaIzq = " ";
        String piernaDer = " ";

        if (fallos >= 1) {
            cabeza = "O";
        }
        if (fallos >= 2) {
            cuerpo = "|";
        }
        if (fallos >= 3) {
            brazoIzq = "/";
        }
        if (fallos >= 4) {
            brazoDer = "\\";
        }
        if (fallos >= 5) {
            piernaIzq = "/";
        }
        if (fallos >= 6) {
            piernaDer = "\\";
        }

        String dibujo = "";
        dibujo = dibujo + "  +---+\n";
        dibujo = dibujo + "  |   |\n";
        dibujo = dibujo + "  " + cabeza + "   |\n";
        dibujo = dibujo + " " + brazoIzq + cuerpo + brazoDer + "  |\n";
        dibujo = dibujo + " " + piernaIzq + " " + piernaDer + "  |\n";
        dibujo = dibujo + "      |\n";
        dibujo = dibujo + "=========";
        return dibujo;
    }
}
