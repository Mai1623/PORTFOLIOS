import java.util.Scanner;

/** Acceso mediante PIN con un máximo de tres intentos. */
public class EjercicioAmpliacion {
    public static void main(String[] args) {
        final int pinCorrecto = 2580;
        int intentos = 0;
        boolean accesoConcedido = false;
        Scanner teclado = new Scanner(System.in);

        while (intentos < 3 && !accesoConcedido) {
            System.out.print("Introduce el PIN: ");
            int pin = teclado.nextInt();
            intentos++;

            if (pin == pinCorrecto) {
                accesoConcedido = true;
                System.out.println("Acceso concedido en " + intentos + " intento(s).");
            } else {
                System.out.println("PIN incorrecto. Te quedan " + (3 - intentos) + " intentos.");
            }
        }

        if (!accesoConcedido) System.out.println("Acceso bloqueado.");
        teclado.close();
    }
}
