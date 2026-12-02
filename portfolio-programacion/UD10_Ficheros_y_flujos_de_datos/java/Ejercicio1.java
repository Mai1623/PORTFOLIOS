import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class Ejercicio1 {
    public static void main(String[] args) {
        try {
            // Leemos los datos de los alumnos del archivo XML.
            File archivo = new File("UD10_Ficheros_y_flujos_de_datos/alumnos.xml");
            DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();
            DocumentBuilder constructor = fabrica.newDocumentBuilder();
            Document documento = constructor.parse(archivo);

            NodeList alumnos = documento.getElementsByTagName("alumno");

            for (int i = 0; i < alumnos.getLength(); i++) {
                Element alumno = (Element) alumnos.item(i);
                String nombre = alumno.getElementsByTagName("nombre").item(0).getTextContent();
                String nota = alumno.getElementsByTagName("nota").item(0).getTextContent();

                System.out.println("Nombre: " + nombre);
                System.out.println("Nota: " + nota);
            }
        } catch (Exception e) {
            System.out.println("No se ha podido leer el archivo XML.");
        }
    }
}
