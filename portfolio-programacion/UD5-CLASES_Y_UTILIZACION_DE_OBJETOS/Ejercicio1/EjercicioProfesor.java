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
    Profesor                    nombre, especialidad, departamento, email       impartirClase(), corregir(), mostrarDatos()



Pregunta adicional: ¿Qué atributos podrían cambiar durante la ejecución del programa?

*/
package Ejercicio1;

/**
 *
 * @author 06_1DAW
 */
public class EjercicioProfesor {
    // Atributos
    String nombre;
    String especialidad;
    String departamento;
    String email;
    
    // Metodos
    void impartirClase(){
        System.out.println("Imparte clase. ");
    };
    void corregir(){
        System.out.println("Está corrigiendo. ");
    };
    void  mostrarDatos(){
        System.out.println("Mostrar datos. ");
    };
}
