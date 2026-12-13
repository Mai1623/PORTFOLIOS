/*
Crea una clase UtilidadesNumericas que incluya los siguientes métodos estáticos:
factorial(int numero): devuelve el factorial de un número.
esPrimo(int numero): comprueba si un número es primo.
potencia(int base, int exponente): calcula una potencia sin utilizar Math.pow().
generarAleatorio(int minimo, int maximo): devuelve un número aleatorio comprendido entre ambos límites, incluidos.
En el método main:
Solicita un número al usuario.
Comprueba si es primo.
Calcula su factorial.
Solicita una base y un exponente y calcula la potencia.
Genera cinco números aleatorios dentro de un intervalo indicado por el usuario.
Condiciones:
El factorial solo se calculará para números enteros no negativos.
Un número negativo no se considera primo.
El exponente será no negativo.
El valor mínimo del intervalo aleatorio no puede superar al máximo.
Objetivo: desarrollar una clase de utilidades reutilizable mediante métodos estáticos.

*/
package Ejercicio34;

/**
 *
 * @author mai_n
 */



import java.util.Scanner;

public class Prueba {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // aqui pido un numero para comprobar si es primo y calcular su factorial
        System.out.print("introduce un numero: ");
        int numero = teclado.nextInt();

        // aqui compruebo si el numero es primo
        System.out.println("es primo: " +
                UtilidadesNumericas.esPrimo(numero));

        // aqui compruebo que el numero no sea negativo antes de calcular el factorial
        if (numero >= 0) {
            System.out.println("factorial: " +
                    UtilidadesNumericas.factorial(numero));
        } else {
            System.out.println("no se puede calcular el factorial de un numero negativo");
        }

        // aqui pido una base y un exponente para calcular la potencia
        System.out.print("introduce la base: ");
        int base = teclado.nextInt();

        System.out.print("introduce el exponente: ");
        int exponente = teclado.nextInt();

        // aqui compruebo que el exponente no sea negativo
        if (exponente >= 0) {
            System.out.println("resultado de la potencia: " +
                    UtilidadesNumericas.potencia(base, exponente));
        } else {
            System.out.println("el exponente no puede ser negativo");
        }

        // aqui pido los limites para generar numeros aleatorios
        System.out.print("introduce el minimo: ");
        int minimo = teclado.nextInt();

        System.out.print("introduce el maximo: ");
        int maximo = teclado.nextInt();

        // aqui compruebo que el minimo no sea mayor que el maximo
        if (minimo <= maximo) {

            // aqui genero y muestro cinco numeros aleatorios
            for (int i = 1; i <= 5; i++) {

                System.out.println("numero aleatorio " + i + ": " +
                        UtilidadesNumericas.generarAleatorio(minimo, maximo));
            }

        } else {
            System.out.println("el minimo no puede ser mayor que el maximo");
        }

        teclado.close();
    }
}
