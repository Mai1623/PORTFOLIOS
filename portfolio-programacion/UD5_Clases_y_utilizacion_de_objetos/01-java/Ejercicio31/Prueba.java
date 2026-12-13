/*
Crea una clase ConversorTemperaturas que incluya los siguientes métodos estáticos:
    celsiusAFahrenheit(double celsius): convierte grados Celsius a Fahrenheit.
    fahrenheitACelsius(double fahrenheit): convierte grados Fahrenheit a Celsius.
    celsiusAKelvin(double celsius): convierte grados Celsius a Kelvin.
Fórmulas:
    F=C95+32
    C=(F-32)59
    K=C+273.15
En el método main:
    Solicita una temperatura al usuario.
    Muestra su equivalencia en las otras dos unidades.
    Utiliza directamente los métodos estáticos, sin crear objetos de ConversorTemperaturas.
Objetivo: utilizar métodos estáticos para realizar operaciones independientes del estado de un objeto.

*/
package Ejercicio31;

/**
 *
 * @author Maitane Navarro
 */



import java.util.Scanner;

public class Prueba {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // aqui pido al usuario una temperatura en celsius
        System.out.print("introduce una temperatura en celsius: ");
        double celsius = teclado.nextDouble();

        // aqui realizo las conversiones utilizando los metodos estaticos
        double fahrenheit = ConversorTemperaturas.celsiusAFahrenheit(celsius);

        double kelvin = ConversorTemperaturas.celsiusAKelvin(celsius);

        // aqui muestro los resultados
        System.out.println("grados fahrenheit: " + fahrenheit);

        System.out.println("grados kelvin: " + kelvin);

        teclado.close();
    }
}
