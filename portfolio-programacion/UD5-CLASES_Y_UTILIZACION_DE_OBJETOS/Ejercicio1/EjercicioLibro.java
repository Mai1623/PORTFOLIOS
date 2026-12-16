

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
    Libro                       título, autor, ISBN, disponible                 prestar(), devolver(), mostrarDatos()



Pregunta adicional: ¿Qué atributos podrían cambiar durante la ejecución del programa?
    Cambian los metodos por ejemplo si esta estudiando o no.
*/


/**
 *
 * @author mai_n
 */
public class EjercicioLibro {
    String titulo;
    String autor;
    String ISBN;
    boolean disponible;

    void prestarLibro() {}
    void devolverLibro() {}
    void mostrarInformacion() {}
}

