/*
Crea una clase Alumno con los siguientes atributos:
    nombre (String), atributo de instancia.
    edad (int), atributo de instancia.
    numeroAlumnos (int), atributo estático.
Implementa un constructor que inicialice el nombre y la edad e incremente el contador cada vez que se cree un alumno.
Añade un método estático getNumeroAlumnos() que devuelva el número total de alumnos creados.
En main:
    Crea cuatro alumnos.
    Muestra el nombre de cada uno.
    Consulta el número total de alumnos mediante el método estático.
Objetivo: comprender la diferencia entre atributos de instancia y atributos estáticos.
 */
package Ejercicio35;

/**
 *
 * @author 06_1DAW
 */
public class Alumno {

    // atributos
    private String nombre;
    private int edad;

    // atributo estatico 
    private static int numeroAlumnos = 0;

    // Constructor contador
    public Alumno(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        numeroAlumnos++;
    }

    // mostrar informacion
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Numero alumno: " + numeroAlumnos + "\n");
    }

    public static int getAlumnos() {
        return numeroAlumnos;
    }
    
}
