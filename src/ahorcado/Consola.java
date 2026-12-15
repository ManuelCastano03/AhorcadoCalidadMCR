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

    // Pide el nombre de un jugador hasta que no este vacio
    public String leerNombre(int numero) {
        while (true) {
            System.out.print("Nombre del jugador " + numero + ": ");
            String nombre = teclado.nextLine().trim();
            if (nombre.length() > 0) {
                return nombre;
            }
            System.out.println("El nombre no puede estar vacio.");
        }
    }

    // Pide la palabra secreta sin que la vea el otro jugador
    public String leerPalabraSecreta(String nombre) {
        while (true) {
            System.out.print(nombre + ", escribe la palabra secreta (que no mire el otro): ");
            String texto;
            if (System.console() != null) {
                // En una consola de verdad no se ve lo que se escribe
                texto = new String(System.console().readPassword());
            } else {
                // En la consola de Eclipse no se puede ocultar
                texto = teclado.nextLine();
            }
            texto = texto.trim().toLowerCase();

            if (esPalabraValida(texto)) {
                limpiarPantalla();
                return texto;
            }
            System.out.println("La palabra solo puede tener letras y minimo 2.");
        }
    }

    // Una palabra valida tiene al menos 2 caracteres y todos son letras
    private boolean esPalabraValida(String texto) {
        if (texto.length() < 2) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isLetter(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Imprime lineas en blanco para que la palabra desaparezca de la pantalla
    public void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    // Pide la opcion del menu hasta que escriba 1 o 2
    public int leerOpcion() {
        while (true) {
            System.out.print("Elige una opcion (1 o 2): ");
            String texto = teclado.nextLine().trim();
            if (texto.equals("1")) {
                return 1;
            }
            if (texto.equals("2")) {
                return 2;
            }
            System.out.println("Opcion no valida.");
        }
    }

    public void mostrar(String mensaje) {
        System.out.println(mensaje);
    }
}
