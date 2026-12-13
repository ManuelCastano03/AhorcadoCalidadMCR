package ahorcado;

import java.util.Scanner;

public class Consola {

    private Scanner teclado = new Scanner(System.in);

    // Pide una letra hasta que el usuario escriba una sola letra
    public char leerLetra() {
        while (true) {
            System.out.print("Introduce una letra: ");
            String texto = teclado.nextLine().trim().toLowerCase();

            if (texto.length() == 1 && Character.isLetter(texto.charAt(0))) {
                return texto.charAt(0);
            }
            System.out.println("Tienes que escribir una sola letra.");
        }
    }

    public void mostrar(String mensaje) {
        System.out.println(mensaje);
    }
}
