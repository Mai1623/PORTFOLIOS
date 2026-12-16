/*
Ampliación: clase ReservaHotel
Ampliación
Crea una clase ReservaHotel que permita representar una reserva.
Atributos:
    Nombre del cliente.
    Número de noches.
    Precio por noche.
    Descuento aplicado.
Métodos:
    calcularPrecioSinDescuento().
    calcularPrecioFinal().
    esEstanciaLarga(): devuelve true si la reserva supera las siete noches.
    mostrarFactura().
Condición: si la estancia supera las siete noches, el cliente obtiene un descuento del 10 %.
*/
package Ejercicio12;

/**
 *
 * @author mai_n
 */

public class ReservaHotel {

    // Atributos
    String nombreCliente;
    int numeroNoches;
    double precioPorNoche;
    double descuento;

    // Constructor
    public ReservaHotel(String nombre, int noches, double precio) {
        nombreCliente = nombre;
        numeroNoches = noches;
        precioPorNoche = precio;
        descuento = 0;
    }

    // 1. Calcular precio sin descuento
    public double calcularPrecioSinDescuento() {
        return numeroNoches * precioPorNoche;
    }

    // 2. Calcular precio final
    public double calcularPrecioFinal() {

        if (esEstanciaLarga()) {
            descuento = 10;
        } else {
            descuento = 0;
        }

        double precio = calcularPrecioSinDescuento();

        return precio - (precio * descuento / 100);
    }

    // 3. Comprobar si es estancia larga
    public boolean esEstanciaLarga() {
        return numeroNoches > 7;
    }

    // 4. Mostrar factura
    public void mostrarFactura() {

        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Noches: " + numeroNoches);
        System.out.println("Precio por noche: " + precioPorNoche);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Precio final: " + calcularPrecioFinal());
    }
}
