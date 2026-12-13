/*
Crea una clase Rectangulo con los atributos privados:
    base (double).
    altura (double).
Implementa:
    Un constructor que inicialice ambos atributos.
    Un método de instancia calcularArea() que devuelva el área del rectángulo.
    Un método de instancia calcularPerimetro() que devuelva el perímetro.
    Un método estático calcularArea(double base, double altura) que calcule el área a partir de los parámetros recibidos.
En main:
    Crea dos objetos Rectangulo con dimensiones diferentes.
    Calcula sus áreas y perímetros utilizando los métodos de instancia.
    Calcula el área de otro rectángulo sin crear un objeto, utilizando el método estático.
    Pregunta: ¿Por qué el método calcularArea() necesita un objeto y el método calcularArea(double, double) no?
Objetivo: distinguir claramente entre métodos de instancia y métodos estáticos.
 */
package Ejercicio33;

/**
 *
 * @author mai_n
 */



public class Prueba {

    public static void main(String[] args) {

        // aqui creo el primer rectangulo
        Rectangulo rectangulo1 = new Rectangulo(5, 3);

        // aqui creo el segundo rectangulo
        Rectangulo rectangulo2 = new Rectangulo(8, 4);

        // aqui calculo el area y el perimetro del primer rectangulo
        System.out.println("area del primer rectangulo: " +
                rectangulo1.calcularArea());

        System.out.println("perimetro del primer rectangulo: " +
                rectangulo1.calcularPerimetro());

        // aqui calculo el area y el perimetro del segundo rectangulo
        System.out.println("area del segundo rectangulo: " +
                rectangulo2.calcularArea());

        System.out.println("perimetro del segundo rectangulo: " +
                rectangulo2.calcularPerimetro());

        // aqui calculo otra area sin crear un objeto
        System.out.println("area sin crear objeto: " +
                Rectangulo.calcularArea(6, 2));
    }
}
