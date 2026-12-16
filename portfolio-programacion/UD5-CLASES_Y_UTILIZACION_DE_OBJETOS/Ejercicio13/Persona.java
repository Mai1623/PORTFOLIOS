/*

Nivel básico
Enunciado
Partimos de la clase Persona:
public class Persona {

    String nombre;
    int edad;

    void saludar() {
        System.out.println("Hola, soy " + nombre);
    }

}
Crea una clase Main que:
Cree un objeto de tipo Persona.
Asigne el nombre "Laura".
Asigne la edad 22.
Ejecute el método saludar().
Muestre también la edad.


*/
package Ejercicio13;

/**
 *
 * @author Maitane Navarro
 */

public class Persona {

    // atributos
    String nombre;
    int edad;

    
    // metodos
    void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
   
    void saludar1() {
        System.out.println("Tengo " + edad + " años.");
    }

}
