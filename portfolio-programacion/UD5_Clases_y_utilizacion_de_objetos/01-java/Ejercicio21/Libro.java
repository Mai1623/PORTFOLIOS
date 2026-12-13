/*

Crea una clase Libro con los atributos:
    ●	titulo (String).
    ●	autor (String).
    ●	numeroPaginas (int).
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


public class Libro {

    // Atributos
    String titulo;
    String autor;
    int numPagina;

    // Constructor 1
    public Libro(String titulo, String autor) {

        this.titulo = titulo;
        this.autor = autor;
        numPagina = 100;
    }

    // Constructor 2 
    public Libro(String titulo, String autor, int numPagina) {

        this.titulo = titulo;
        this.autor = autor;
        this.numPagina = numPagina;
    }

    // Constructor 3 sin parametro
    public Libro() {
        
    }
    
    // Método para mostrar información
    public void mostrarInformacion() {

        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numPagina);
    }
}
