/*
 
Crea una clase Calculadora con los siguientes métodos estáticos:
    sumar(int a, int b): devuelve la suma.
    restar(int a, int b): devuelve la resta.
    multiplicar(int a, int b): devuelve el producto.
    dividir(double a, double b): devuelve la división.
En el método main:
    Realiza varias operaciones utilizando los métodos de Calculadora.
    Muestra los resultados.
    Comprueba qué sucede al intentar dividir entre cero. Modifica el método para
    controlar esta situación.
Objetivo: declarar e invocar métodos estáticos desde otra clase.

*/
package Ejercicio30;

/**
 *
 * @author Maitane Navarro
 */

public class Calculadora {

    // sumar 
    public static int sumar(int a, int b){
    return a + b;
    }
    
    // restar 
    public static int restar(int a, int b){
    return a - b;
    }
    
    // multiplicar 
    public static int multiplicar(int a, int b){
    return a * b;
    }  
    
    // dividir 
    public static double dividir(double a, double b){
        if (b == 0){
            System.out.println("No se puede dividir entre 0.");
            return 0;
        }
        return a / b;
    }
}
