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



public class Rectangulo {

    // aqui guardo las dimensiones del rectangulo
    private double base;
    private double altura;

    // este constructor inicializa la base y la altura
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // este metodo calcula el area del propio rectangulo
    public double calcularArea() {
        return base * altura;
    }

    // este metodo calcula el perimetro del propio rectangulo
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    // este metodo calcula el area sin necesitar crear un objeto
    public static double calcularArea(double base, double altura) {
        return base * altura;
    }
}
