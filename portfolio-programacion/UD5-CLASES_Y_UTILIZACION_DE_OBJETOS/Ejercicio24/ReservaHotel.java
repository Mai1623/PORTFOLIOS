/*

Crea una clase ReservaHotel con los siguientes atributos:
    ●	nombreCliente (String).
    ●	numeroNoches (int).
    ●	precioNoche (double).
Implementa los siguientes constructores:
    1.	Uno que reciba únicamente el nombre del cliente. El número de noches será 1 y el precio por noche será 50 €.
    2.	Otro que reciba el nombre del cliente y el número de noches. El precio por noche será 50 €.
    3.	Otro que reciba los tres atributos.
Añade los siguientes métodos:
    ●	calcularTotal(): devuelve el importe total de la reserva.
    ●	mostrarReserva(): muestra el nombre del cliente, las noches reservadas y el importe total.
En el método main:
    1.	Crea tres reservas utilizando los tres constructores.
    2.	Muestra la información de cada reserva.
    3.	Comprueba que cada constructor establece correctamente los valores iniciales.
Objetivo: integrar constructores sobrecargados, inicialización de atributos y métodos de instancia.

*/
package Ejercicio24;

/**
 *
 * @author mai_n
 */

public class ReservaHotel {
    // atributos
    String nombreCliente;
    int numeroNoches;
    double precioNoche;
    
    // constructor 1, solo nombre
    public ReservaHotel(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.numeroNoches = 1;
        this.precioNoche = 50;
    }
        
    // constructor 2, nombre y numero noches
    public ReservaHotel(String nombreCliente, int numeroNoches) {
        this.nombreCliente = nombreCliente;
        this.numeroNoches = numeroNoches;
        this.precioNoche = 50;
    }
    // constructor 3, nombre, numero noches, precio
    public ReservaHotel(String nombreCliente, int numeroNoches, double precioNoche) {
        this.nombreCliente = nombreCliente;
        this.numeroNoches = numeroNoches;
        this.precioNoche = precioNoche;
    }
    
    // calculo total de reserva
    public double calcularTotal() {
        return numeroNoches * precioNoche;
    }
    // mostrar informacion reservas
    public void mostrarReserva() {
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Noches reservadas: " + numeroNoches);
        System.out.println("Precio total: " + calcularTotal() + " euros");
    }
}
