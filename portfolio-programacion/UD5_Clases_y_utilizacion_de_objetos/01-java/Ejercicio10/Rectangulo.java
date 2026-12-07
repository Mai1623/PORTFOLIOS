/*

Nivel intermedio
Enunciado
Crea una clase Rectangulo con dos atributos:
    base
    altura
Implementa los siguientes métodos:
    calcularArea(): devuelve el área.
    calcularPerimetro(): devuelve el perímetro.
    esCuadrado(): devuelve true si ambos lados son iguales.
    mostrarInformacion(): muestra las dimensiones, el área y el perímetro.

*/
package Ejercicio10;

/**
    @author Maitane Navarro
 */

public class Rectangulo {
    // Atributos
    int base;
    int altura;
    
    // Metodos

    // Calcula el area
    public double calcularArea() {
        return base * altura;
    }

    // Calcula el perimetro
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    // Comprueba si es un cuadrado
    public boolean esCuadrado() {
        return base == altura;
    }

    // Muestra la informacion del rectangulo
    public void mostrarInformacion() {
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + calcularArea());
        System.out.println("Perímetro: " + calcularPerimetro());
        System.out.println("¿Es un cuadrado?: " + esCuadrado());
    }
}
