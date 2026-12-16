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



public class UtilidadesNumericas {

    // este metodo calcula el factorial de un numero
    public static long factorial(int numero) {

        if (numero < 0) {
            return -1;
        }

        long resultado = 1;

        for (int i = 1; i <= numero; i++) {
            resultado = resultado * i;
        }

        return resultado;
    }

    // este metodo comprueba si un numero es primo
    public static boolean esPrimo(int numero) {

        if (numero < 2) {
            return false;
        }

        for (int i = 2; i < numero; i++) {

            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    // este metodo calcula una potencia sin utilizar math.pow
    public static long potencia(int base, int exponente) {

        if (exponente < 0) {
            return -1;
        }

        long resultado = 1;

        for (int i = 1; i <= exponente; i++) {
            resultado = resultado * base;
        }

        return resultado;
    }

    // este metodo genera un numero aleatorio entre dos limites
    public static int generarAleatorio(int minimo, int maximo) {

        if (minimo > maximo) {
            return -1;
        }

        return (int) (Math.random() * (maximo - minimo + 1)) + minimo;
    }
}
