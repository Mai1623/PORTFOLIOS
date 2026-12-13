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
public class Prueba {

    public static void main(String[] args) {
        //  creacion de 4 alumnos
        Alumno alum1 = new Alumno("Pepe", 33);
        Alumno alum2 = new Alumno("Paco", 45);
        Alumno alum3 = new Alumno("Patxi", 12);
        Alumno alum4 = new Alumno("Patxiiiiii", 34);

        System.out.println("Numero alumnos: " + Alumno.getAlumnos() + "\n");
        
       // mostrar informacion
        alum1.mostrarInformacion();
        alum2.mostrarInformacion();
        alum3.mostrarInformacion();
        alum4.mostrarInformacion();

    }
}
