/*

Crea una clase Coche con los siguientes atributos:
    ●	marca (String).
    ●	modelo (String).
    ●	velocidad (int).
Implementa dos constructores:
1.	Un constructor sin parámetros que inicialice los atributos con estos valores:
    ○	Marca: «Desconocida».
    ○	Modelo: «Sin modelo».
    ○	Velocidad: 0.
2.	Un constructor que reciba la marca y el modelo. La velocidad inicial será 0.
Añade un método mostrarInformacion() que muestre todos los datos del coche.
En el método main, crea tres coches: uno con el constructor sin parámetros y dos utilizando el constructor con parámetros.
Objetivo: utilizar diferentes constructores para establecer distintos estados iniciales.


*/
package Ejercicio22;

/**
 *
 * @author 06_1DAW
 */

public class Prueba {
    public static void main(String[] args) {
        
        // crear constructor coche sin parametros
        Coche c1 = new Coche();
        
        // dos coches con marca y modelo 
        Coche c2 = new Coche("Seat", "Ibiza");
        Coche c3 = new Coche("Toyota", "Peugeot");

        // mostrar informacion coches
        c1.mostrarInformacion();
        c2.mostrarInformacion();
        c3.mostrarInformacion();
                
    }
}
