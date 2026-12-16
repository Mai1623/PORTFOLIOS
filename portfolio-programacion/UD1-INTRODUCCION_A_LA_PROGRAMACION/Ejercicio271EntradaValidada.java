import java.util.Scanner;

/**
 * Versión con validación de entradas del ejercicio del precio de cine.
 * Conserva las tarifas y condiciones del enunciado original.
 */
public class Ejercicio271EntradaValidada {
    private static final int EDAD_LIMITE_INFANTIL = 12;
    private static final int EDAD_LIMITE_ADULTO = 65;
    private static final double PRECIO_INFANTIL = 5.0;
    private static final double PRECIO_NORMAL = 8.0;
    private static final double PRECIO_MAYOR = 6.0;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nombre;

        do {
            System.out.print("Introduce el nombre del cliente: ");
            nombre = teclado.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
            }
        } while (nombre.isEmpty());

        int edad;
        while (true) {
            System.out.print("Introduce la edad del cliente: ");
            if (!teclado.hasNextInt()) {
                teclado.next();
                System.out.println("Introduce la edad con un número entero.");
                continue;
            }

            edad = teclado.nextInt();
            if (edad < 0) {
                System.out.println("La edad no puede ser negativa.");
                continue;
            }
            break;
        }

        double precio = calcularPrecio(edad);
        System.out.println("Cliente: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.printf("Precio entrada: %.2f€%n", precio);
        teclado.close();
    }

    private static double calcularPrecio(int edad) {
        if (edad < EDAD_LIMITE_INFANTIL) {
            return PRECIO_INFANTIL;
        }
        if (edad < EDAD_LIMITE_ADULTO) {
            return PRECIO_NORMAL;
        }
        return PRECIO_MAYOR;
    }
}
