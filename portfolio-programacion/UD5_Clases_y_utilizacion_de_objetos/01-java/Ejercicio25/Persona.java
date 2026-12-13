/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio25;

/**
 *
 * @author 06_1DAW
 */

public class Persona {
    // Atributos
    private String nombre;
    private int edad;
    
    // 1. Contructor que reciba el nombre y la edad
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
       
    // 2. Un getter para cada atributo
   public String getNombre(){
       return nombre;
   }
      public int getEdad(){
       return edad;
   }
    
    // 3. Un setter para cada atributo
    public String setNombre(String nombre){
       this.nombre = nombre;
        return nombre;
    }
    
    public int setEdad(int edad){
        if (edad <=0){
            this.edad=edad;
            } else {
            System.out.println("Edad no puede ser negativa");
        }
        return 0;
    }

    // 4. El setter de edad debe impedir que se asignen valores negativos

    // 5. Un metodo  mostrarInformacion().
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }    
    
}
