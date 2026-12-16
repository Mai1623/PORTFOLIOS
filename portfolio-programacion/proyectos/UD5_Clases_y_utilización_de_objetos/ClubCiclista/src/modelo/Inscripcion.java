/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package modelo;

/**
 *
 * @author 15_1DAW
 */
public class Inscripcion {

    private Ciclista ciclista;
    private Ruta ruta;
    private double velocidadMedia;
    private static int totalInscripciones = 0;

    public Inscripcion(Ciclista ciclista, Ruta ruta, double velocidadMedia) {
        if (ciclista != null) {
            this.ciclista = ciclista;
        }else{
            System.out.println("La inscripcion debe tener un ciclista");
        }
        
        if (ruta != null){
        this.ruta = ruta;
        }else{
            System.out.println("La inscripcion debe tener una ruta");
        }
        
        if(velocidadMedia > 0){
        this.velocidadMedia = velocidadMedia;
        }else{
            System.out.println("La velocidad media estimada debe ser positiva");
        }
        
        totalInscripciones++;
    }
    
    public Ciclista getCiclista(){
        return ciclista;
    }
    public Ruta getRuta() {
        return ruta;
    }

    public double getVelocidadMedia() {
        return velocidadMedia;
    }

    public static int getTotalInscripciones() {
        return totalInscripciones;
    }

    public double calcularTiempoEstimado() {
        return ruta.getDistancia() / velocidadMedia;
    }

    public void mostrarInformacion() {
        System.out.println("INSCRIPCIÓN");
        System.out.println("Ciclista: " + ciclista.getNombre());
        System.out.println("Ruta: " + ruta.getNombre());
        System.out.println("Velocidad media estimada: " + velocidadMedia + " km/h");
    }
}
