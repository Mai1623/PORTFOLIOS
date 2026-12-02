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
    Aula                        número, capacidad, planta, ocupada              abrir(), cerrar(), reservar()


Pregunta adicional: ¿Qué atributos podrían cambiar durante la ejecución del programa?

*/




package Ejercicio1;

/**
 *
 * @author 06_1DAW
 */
public class EjercicioAula {
            int numero;
            int capacidad;
            int planta;
            boolean ocupada;

            void abrirAula() {}
            void cerrarAula() {}
            void reservarAula() {}
        }