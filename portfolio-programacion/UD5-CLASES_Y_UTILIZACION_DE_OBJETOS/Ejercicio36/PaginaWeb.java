/*
Crea una clase PaginaWeb con los siguientes atributos:
    titulo (String), atributo de instancia.
    visitas (int), atributo estático.
Implementa:
    Un constructor que reciba el título.
    Un método de instancia visitar() que incremente el contador de visitas.
    Un método estático getVisitas() que devuelva el total de visitas.
En main:
    Crea tres páginas web.
    Visita varias veces cada página.
    Muestra el total de visitas.
Pregunta: ¿Por qué el contador debe ser estático si queremos conocer el total de visitas de todas las páginas?
 */
package Ejercicio36;

/**
 *
 * @author 06_1DAW
 */

public class PaginaWeb {
    // atributos
    String titulo;
    
    // atributo estatico
    static int visitas;
    
    // Constructor contador
    public PaginaWeb(String titulo) {
        this.titulo = titulo;
        visitas++;
    }
    
}
