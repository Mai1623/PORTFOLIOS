import java.util.Scanner;

/** Factorial con validación de entrada, números negativos y desbordamiento. */
public class Ejercicio25FactorialSeguro {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un número entero no negativo: ");

        if (!teclado.hasNextInt()) {
            System.out.println("Error: debes introducir un número entero.");
            teclado.close();
            return;
        }

        int numero = teclado.nextInt();
        if (numero < 0) {
            System.out.println("Error: el factorial no está definido para números negativos.");
            teclado.close();
            return;
        }

        try {
            long factorial = 1;
            for (int i = 2; i <= numero; i++) {
                factorial = Math.multiplyExact(factorial, (long) i);
            }
            System.out.println("El factorial de " + numero + " es: " + factorial);
        } catch (ArithmeticException error) {
            System.out.println("Error: el resultado es demasiado grande para almacenarlo.");
        } finally {
            teclado.close();
        }
    }
}
