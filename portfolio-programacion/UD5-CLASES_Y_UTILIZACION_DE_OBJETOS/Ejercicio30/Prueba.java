/*
Crea una clase Calculadora con los siguientes métodos estáticos:
    sumar(int a, int b): devuelve la suma.
    restar(int a, int b): devuelve la resta.
    multiplicar(int a, int b): devuelve el producto.
    dividir(double a, double b): devuelve la división.
En el método main:
    Realiza varias operaciones utilizando los métodos de Calculadora.
    Muestra los resultados.
    Comprueba qué sucede al intentar dividir entre cero. Modifica el método para controlar esta situación.
Objetivo: declarar e invocar métodos estáticos desde otra clase.
*/
package Ejercicio30;

/**
 *
 * @author Maitane Navarro
 */

public class Prueba {
    public static void main(String[] args) {
        // operaciones
        int resultadoSuma = Calculadora.sumar (10, 5);
        int resultadoResta = Calculadora.restar (10,4);
        int resultadoMultiplicacion = Calculadora.multiplicar (10, 5);
        double resultadoDivision = Calculadora.dividir (10, 5);
        
        // aqui compruebo que pasa cuando intento dividir entre cero
        System.out.println("division entre cero: " + Calculadora.dividir(10, 0));
        
        System.out.println("suma: " + resultadoSuma);
        System.out.println("resta: " + resultadoResta);
        System.out.println("multiplicacion: " + resultadoMultiplicacion);
        System.out.println("division: " + resultadoDivision);
    }
        
}
