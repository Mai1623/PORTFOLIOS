package Ejercicio1;

/*

Identificando objetos
Nivel básico
Una aplicación de gestión de un centro educativo necesita representar diferentes elementos.
Identifica posibles clases y, para cada una, indica al menos cuatro atributos y tres métodos.
    Elementos:
        Un alumno.
        Un profesor.
        Un aula.
        Un libro de biblioteca.
    Ejemplo de solución:
    Clase                       Atributos                                       Métodos
    Alumno                      nombre, edad, curso, expediente                 estudiar(), matricularse(), mostrarDatos()


Pregunta adicional: ¿Qué atributos podrían cambiar durante la ejecución del programa?
    Cambian los metodos por ejemplo si esta estudiando o no.
*/

/**
 *
 * @author 06_1DAW
 */

public class EjercicioClase{
    // Atributos
    String nombre;
    int edad;
    int curso;
    String expediente;
    
    // Metodos
    void estudiar(){
        System.out.println("Está estudiando.");
    };
    
    void matricularse(){
        System.out.println("Está matriculado. ");
        
    };
    
    void mostrarDatos(){
        System.out.println("Muestro datos. ");
        
    };    
               
}


