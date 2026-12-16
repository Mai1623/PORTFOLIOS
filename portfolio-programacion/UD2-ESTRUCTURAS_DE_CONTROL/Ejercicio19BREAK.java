import java.util.Scanner;

/** Controla el acceso con PIN, limita los intentos y muestra un menú. */
public class Ejercicio19BREAK {
    public static void main(String[] args) {
        final int pinCorrecto = 2580;
        int intentos = 0;
        boolean accesoConcedido = false;
        Scanner teclado = new Scanner(System.in);

        while (intentos < 3) {
            System.out.print("Introduce el PIN: ");
            int pin = teclado.nextInt();
            intentos++;

            if (pin == pinCorrecto) {
                accesoConcedido = true;
                System.out.println("PIN correcto. Acceso concedido.");
                break;
            }
            System.out.println("PIN incorrecto. Te quedan " + (3 - intentos) + " intentos.");
        }

        if (accesoConcedido) {
            System.out.println("1. Ver perfil");
            System.out.println("2. Cerrar sesión");
            System.out.print("Elige una opción: ");
            int opcion = teclado.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Mostrando perfil.");
                    break;
                case 2:
                    System.out.println("Sesión cerrada.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } else {
            System.out.println("Acceso bloqueado.");
        }
        teclado.close();
    }
}
