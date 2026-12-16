/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio25;

/**
 *
 * @author 06_1DAW
 */
public class Prueba {
    public static void main(String[] args) {
        
    // Crear dos personas
        Persona p1 = new Persona("Maitane", 30);

        // Crear otro libro con el segundo constructor
        Persona p2 = new Persona("Pepe ", 25);
    
// Muestra sus datos
        p1.mostrarInformacion();
        p2.mostrarInformacion();
        
// Modifica la edad de una de ellas
        p1.setEdad(26);
            
// Intenta asignarle una edad negativa
        p1.setEdad(-5);

             
        // comprobar edad incorrecta
        System.out.println("Después de las modificaciones:");
        p1.mostrarInformacion();
    }
}
