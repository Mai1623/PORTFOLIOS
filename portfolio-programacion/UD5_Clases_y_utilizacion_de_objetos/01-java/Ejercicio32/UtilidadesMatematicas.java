/*
Utilidades matemáticas
    Crea una clase UtilidadesMatematicas con los siguientes métodos estáticos:
    esPar(int numero): devuelve true si es par.
    esPositivo(int numero): devuelve true si es positivo.
    esMultiplo(int numero, int divisor): devuelve true si el primer número es múltiplo del segundo. Controla el caso de divisor cero.
    mayor(int a, int b): devuelve el mayor de los dos números.
En el método main:
    Solicita dos números.
    Utiliza todos los métodos.
    Muestra los resultados.
Objetivo: crear una pequeña biblioteca de métodos estáticos reutilizables.
*/
package Ejercicio32;

/**
 *
 * @author mai_n
 */

public class UtilidadesMatematicas {

    // este metodo comprueba si un numero es par
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    // este metodo comprueba si un numero es positivo
    public static boolean esPositivo(int numero) {
        return numero > 0;
    }

    // este metodo comprueba si un numero es multiplo de otro
    public static boolean esMultiplo(int numero, int divisor) {

        if (divisor == 0) {
            return false;
        }

        return numero % divisor == 0;
    }

    // este metodo devuelve el numero mayor
    public static int mayor(int a, int b) {

        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
}
