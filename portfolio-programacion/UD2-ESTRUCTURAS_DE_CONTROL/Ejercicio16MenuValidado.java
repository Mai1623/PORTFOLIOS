import java.util.Scanner;

/** Menú del cajero con control de entradas no numéricas. */
public class Ejercicio16MenuValidado {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("=== CAJERO AUTOMÁTICO ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            if (!teclado.hasNextInt()) {
                teclado.next(); // Descarta la entrada que no es un número.
                System.out.println("Entrada no válida. Escribe 1, 2 o 3.");
                continue;
            }

            int opcion = teclado.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Mostrando saldo...");
                    break;
                case 2:
                    System.out.println("Retirando dinero...");
                    break;
                case 3:
                    System.out.println("Gracias por usar el cajero. ¡Adiós!");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }

        teclado.close();
    }
}
