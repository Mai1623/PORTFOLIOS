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
public class Prueba {
    public static void main(String[] args) {
        // reserva 1
        ReservaHotel re1 = new ReservaHotel("Raquel");
        
        // reserva 2
        ReservaHotel re2 = new ReservaHotel("Alaitz", 5);
        
        // reserva 3
        ReservaHotel re3 = new ReservaHotel("Leo", 5, 100);
        
        // mostrar informacion
        re1.mostrarReserva();
        re2.mostrarReserva();
        re3.mostrarReserva();
    }
}
