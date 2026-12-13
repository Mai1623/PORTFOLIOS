/*

Crea una clase Producto con los siguientes atributos privados:
    ●	nombre (String).
    ●	precio (double).
    ●	stock (int).
Implementa:
    1.	Getters para todos los atributos.
    3.	Un setter para el nombre.
    4.	Un setter para el precio que no permita valores negativos.
    5.	Un setter 	Un constructor con los tres parámetros.
    2.	Getters para todos los atributos.
    3.	Un setter para el nombre.
    4.	Un setter para el precio que no permita valores negativos.
    5.	Un setter para el stock que no permita valores negativos.
    6.	Un método calcularValorStock() que devuelva el valor económico de las unidades disponibles.
En main:
    ●	Crea tres productos.
    ●	Modifica el precio y el stock de uno de ellos.
    ●	Intenta establecer un precio negativo.
    ●	Muestra el valor del inventario de cada producto.

 */
package Ejercicio26;

/**
 *
 * @author mai_n
 */
public class Prueba {

    public static void main(String[] args) {
        // crear 3 productos
        Producto producto1 = new Producto("Ordenador", 750.50, 10);
        Producto producto2 = new Producto("Raton", 20.50, 50);
        Producto producto3 = new Producto("Teclado", 35.00, 25);
       
        // modificar precio y stock 1 producto
        producto1.setPrecio(750.99);
        producto1.setStock(15);
       
        // precio negativo
        producto1.setPrecio(-100);
        
        // mostrar precio por producto
        System.out.println ("Valor del inventario:");
        System.out.println (producto1.getNombre() + ": " + producto1.calcularValorStock() + " euros");
        System.out.println (producto2.getNombre() + ": " + producto2.calcularValorStock() + " euros");
        System.out.println (producto3.getNombre() + ": " + producto3.calcularValorStock() + " euros");
    }
}
