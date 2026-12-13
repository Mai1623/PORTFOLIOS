/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio19;

/**
 *
 * @author 06_1DAW
 */

public class Persona {
    // Atributos
    String nombre;
    int  edad;

    
    // Constructor
    
    public Persona(){
    }
    
    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    // Metodo para mostrar los datos
    void personaDatos(){
        System.out.println("Nombre: " + nombre + " " + edad + " años");
    }
}
