/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio6;

/**
 *
 * @author 06_1DAW
 */
public class EjercicioReserva {

    // Guardan los datos de la reserva.

    int numeroReserva;       // Identificador de la reserva.
    int dias;                // Numero de noches reservadas.
    EjercicioHabitacion habitacion;   // Habitacion asociada a la reserva.


    // Utiliza el metodo calcularPrecio de Habitacion para conocer el coste total de la estancia.

    double calcularImporte() {
        return habitacion.calcularPrecio(dias);
    }

}
