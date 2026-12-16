/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package principal;

import modelo.*;
import utilidadesciclismo.FormateadorTiempo;

/**
 *
 * @author Carlos
 * @author Maitane
 */
public class Principal {

    public static void main(String args[]) {
        // Creacion de biciletas
        Bicicleta bici1 = new Bicicleta("Cube", "Stereo Hybrid", TipoBicicleta.MONTANA, 21.5);
        Bicicleta bici2 = new Bicicleta("Orbea", "Orca M30", TipoBicicleta.CARRETERA, 8.2);

        // Creacion de ciclistas
        Ciclista ciclista1 = new Ciclista("Carlos", 18, bici1);
        Ciclista ciclista2 = new Ciclista("Fran", 30, bici2);

        //  Creacion de las rutas
        Ruta ruta1 = new Ruta("Serrania de Ronda", 42.0, 950.0, TipoDificultad.MEDIA, TipoRuta.BICICLETA);
        Ruta ruta2 = new Ruta("Puerto de las Palomas", 25.0, 780.0, TipoDificultad.DIFICIL, TipoRuta.BICICLETA);

        // Creacion de las inscripciones
        Inscripcion ins1 = new Inscripcion(ciclista1, ruta1, 20.0);
        Inscripcion ins2 = new Inscripcion(ciclista2, ruta2, 10.0);

        // Mostrar inforamcion de ciclistas, bicicletas 
        System.out.println("CICLISTAS Y SUS BICICLETAS ");
        ciclista1.mostrarInformacion();
        ciclista2.mostrarInformacion();

        System.out.println("\n");
        System.out.println(" RUTAS DEL CLUB");
        ruta1.mostrarInformacion();
        ruta2.mostrarInformacion();
        System.out.println("\n");

        //Mostrar inscripciones  y tiempo estimado utilizando el java que el profe nos da
        System.out.println("\n");
        System.out.println(" INSCRIPCIONES Y TIEMPO ESTIMADO ");
        FormateadorTiempo formateador = new FormateadorTiempo();

        ins1.mostrarInformacion();
        System.out.println("Tiempo estimado: " + formateador.formatear(ins1.calcularTiempoEstimado()));

        ins2.mostrarInformacion();
        System.out.println("Tiempo estimado: " + formateador.formatear(ins2.calcularTiempoEstimado()));

        System.out.println("\n");

        // Mostrar numero total de ciclistas, rutas e inscripciones mediante metodos estaticos
        System.out.println("\n");
        System.out.println(" RESUMEN DE TOTALES ");
        System.out.println("Total de ciclistas creados: " + Ciclista.getTotalCiclistas());
        System.out.println("Total de rutas creadas: " + Ruta.getTotalRutas());
        System.out.println("Total de inscripciones creadas: " + Inscripcion.getTotalInscripciones());
        System.out.println("\n");
    }
}
