/*

Crea una clase Libro con los atributos:
    titulo (String).
    autor (String).
    numeroPaginas (int).
Implementa dos constructores:
    1.	Un constructor que reciba el título y el autor. El número de páginas se inicializará a 100.
    2.	Un constructor que reciba los tres atributos.
En el método main:
    1.	Crea un libro utilizando el primer constructor.
    2.	Crea otro libro utilizando el segundo.
    3.	Muestra la información de ambos.
Objetivo: comprender la sobrecarga de constructores.

*/
package Ejercicio21;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Crear un libro con el primer constructor
        Libro l1 = new Libro("Libro 1", "Paco");

        // Crear otro libro con el segundo constructor
        Libro l2 = new Libro("Libro 2", "Eusebio", 250);
        
        Libro l3 = new Libro();

        // Mostrar información
        l1.mostrarInformacion();
        l2.mostrarInformacion();
        l3.mostrarInformacion();
    }
}

