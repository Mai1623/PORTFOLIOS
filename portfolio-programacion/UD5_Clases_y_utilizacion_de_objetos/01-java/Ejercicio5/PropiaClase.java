/*

Nivel intermedio
    Una aplicación necesita representar videojuegos.
    Cada videojuego tiene:
        Título.
        Plataforma.
        Año de lanzamiento.
        Precio.
        Si está disponible o no.
    Y permite realizar las siguientes acciones:
        Mostrar información.
        Cambiar el precio.
        Marcar como disponible.
        Marcar como no disponible.
    Tareas:
        Escribe la estructura de la clase Videojuego.
        Declara sus cinco atributos.
        Define los cuatro métodos.
        Añade comentarios para identificar atributos y metodos.
    No es necesario crear todavía objetos ni utilizar constructores.

*/
package Ejercicio5;

/**
 *
 * @author Maitane Navarro
 */

public class PropiaClase {

    // ATRIBUTOS
    String titulo;       // Nombre del videojuego
    String plataforma;   // Consola o plataforma donde se juega
    int anoLanzamiento;   // Año en el que se lanzo
    double precio;       // Precio del videojuego
    boolean disponible; // Indica si está disponible (true o false)

    // METODO 1
    void mostrarInformacion() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Año de lanzamiento: " + anoLanzamiento);
        System.out.println("Precio: " + precio + " euros");
        System.out.println("Disponible: " + disponible);
    }

    // METODO 2
    void cambiarPrecio(double nuevoPrecio) {
        precio = nuevoPrecio;
    }

    // METODO 3
    void marcarDisponible() {
        disponible = true;
    }

    // METODO 4
    void marcarNoDisponible() {
        disponible = false;
    }
}

