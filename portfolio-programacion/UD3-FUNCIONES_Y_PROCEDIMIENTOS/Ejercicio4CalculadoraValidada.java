import java.util.Scanner;

/** Calculadora modular con entrada numérica validada y división protegida. */
public class Ejercicio4CalculadoraValidada {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int primero = leerEntero(teclado, "Mete el primer número: ");
        int segundo = leerEntero(teclado, "Mete el segundo número: ");

        System.out.println("Suma: " + sumar(primero, segundo));
        System.out.println("Resta: " + restar(primero, segundo));
        System.out.println("Multiplicación: " + multiplicar(primero, segundo));
        try {
            System.out.println("División: " + dividir(primero, segundo));
        } catch (ArithmeticException error) {
            System.out.println("Error: " + error.getMessage());
        }

        teclado.close();
    }

    private static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (teclado.hasNextInt()) {
                return teclado.nextInt();
            }
            teclado.next(); // Descarta el texto no numérico para volver a preguntar.
            System.out.println("Entrada no válida. Escribe un número entero.");
        }
    }

    private static int sumar(int a, int b) { return a + b; }
    private static int restar(int a, int b) { return a - b; }
    private static int multiplicar(int a, int b) { return a * b; }

    private static int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("no se puede dividir entre cero.");
        }
        return a / b;
    }
}
