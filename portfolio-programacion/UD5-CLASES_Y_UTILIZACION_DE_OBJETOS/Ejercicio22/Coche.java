/*

Crea una clase Coche con los siguientes atributos:
    marca (String).
    modelo (String).
    velocidad (int).
Implementa dos constructores:
    Un constructor sin parámetros que inicialice los atributos con estos valores:
        Marca: «Desconocida».
        Modelo: «Sin modelo».
        Velocidad: 0.
    Un constructor que reciba la marca y el modelo. La velocidad inicial será 0.
Añade un método mostrarInformacion() que muestre todos los datos del coche.
En el método main, crea tres coches: uno con el constructor sin parámetros y dos utilizando el constructor con parámetros.
Objetivo: utilizar diferentes constructores para establecer distintos estados iniciales.


 */
package Ejercicio22;

/**
 *
 * @author 06_1DAW
 */
public class Coche {

    // atributos
    String marca;
    String modelo;
    int velocidad;

    // constructor sin parametros
    public Coche() {
        this.marca = "Desconocida";
        this.modelo = "Sin modelo";
        this.velocidad = 0;
    }

    // constructor con parametros
    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }
        // mostrar informacion
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidad: " + velocidad + " km/h");

    }
}
