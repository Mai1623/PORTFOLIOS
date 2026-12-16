/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio7;

/**
 *
 * @author Maitane Navarro
 */


public class Temperatura {

    
    // Atributos
    // Guardan las caracteristicas de la temperatura

    double celsius;     // Temperatura en grados Celsius
    String unidad;      // Unidad de medida (por ejemplo, Celsius)

    
    // Metodos
    // Muestra por pantalla la temperatura y su unidad

    void mostrarTemperatura() {
        System.out.println(celsius + " " + unidad);
    }


    /*
        Comprueba si la temperatura es inferior a cero
        Devuelve true si es negativa y false si no lo es
    */

    boolean esTemperaturaNegativa() {
        return celsius < 0;
    }


    /* 
        Convierte los grados Celsius a Fahrenheit
        Fomula: Fahrenheit = (Celsius * 9 / 5) + 32
    */

    double convertirAFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

}

