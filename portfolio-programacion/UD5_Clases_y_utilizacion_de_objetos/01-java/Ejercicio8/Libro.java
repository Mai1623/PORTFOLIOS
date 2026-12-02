/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio8;

/**
 *
 * @author 06_1DAW
 */

public class Libro {

    // Guardan las características de cada libro.

    String titulo;          // Nombre del libro.
    String autor;           // Nombre del autor.
    int numeroPaginas;      // Número total de páginas.
    double precio;          // Precio del libro.


    // Muestra por pantalla todos los datos del libro.

    void mostrarInformacion() {
        System.out.println(titulo);
        System.out.println(autor);
        System.out.println(numeroPaginas);
        System.out.println(precio);
    }


    // Comprueba si el libro tiene más de 300 páginas.
    /*
        Devuelve true si supera las 300 páginas.
        Devuelve false si tiene 300 páginas o menos.
    */

    boolean esLibroExtenso() {
        return numeroPaginas > 300;
    }


    // Recibe un porcentaje de descuento.
    // Calcula cuánto dinero se descuenta y modifica el precio.

    void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

}
