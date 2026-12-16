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



import java.util.Scanner;

public class Prueba {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // aqui pido dos numeros al usuario
        System.out.print("introduce el primer numero: ");
        int numero1 = teclado.nextInt();

        System.out.print("introduce el segundo numero: ");
        int numero2 = teclado.nextInt();

        // aqui compruebo si el primer numero es par y positivo
        System.out.println("el primer numero es par: " +
                UtilidadesMatematicas.esPar(numero1));

        System.out.println("el primer numero es positivo: " +
                UtilidadesMatematicas.esPositivo(numero1));

        // aqui compruebo si el primer numero es multiplo del segundo
        System.out.println("el primer numero es multiplo del segundo: " +
                UtilidadesMatematicas.esMultiplo(numero1, numero2));

        // aqui muestro cual de los dos numeros es mayor
        System.out.println("el numero mayor es: " +
                UtilidadesMatematicas.mayor(numero1, numero2));

        teclado.close();
    }
}
