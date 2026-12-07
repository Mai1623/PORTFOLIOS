/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio6;

/**
 *
 * @author 06_1DAW
 */
public class EjercicioHabitacion {

    // Guardan las características de la habitacion.

    int numero;              // Numero de habitación.
    String tipo;             // Tipo de habitacion (individual, doble, suite...).
    double precioNoche;      // Precio por cada noche.
    boolean ocupada;         // Indica si esta ocupada (true) o libre (false).


    // Cambia el estado de la habitacion a ocupada.
    void reservar() {
        ocupada = true;
    }


    // Cambia el estado de la habitacIOn a libre.
    void liberar() {
        ocupada = false;
    }


    // Devuelve true si estA libre y false si estA ocupada.
    boolean consultarDisponibilidad() {
        return !ocupada;
    }


    // Recibe el numero de dias y calcula el precio total de la estancia.
    double calcularPrecio(int dias) {
        return precioNoche * dias;
    }

}
