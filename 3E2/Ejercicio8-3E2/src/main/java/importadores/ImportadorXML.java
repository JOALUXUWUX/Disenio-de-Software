package importadores;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;

public class ImportadorXML implements Importador {

    @Override
    public void importar(String rutaArchivo) {
        try {
            DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();
            fabrica.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            fabrica.setFeature("http://xml.org/sax/features/external-general-entities", false);
            fabrica.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            fabrica.setXIncludeAware(false);
            fabrica.setExpandEntityReferences(false);

            Document documento = fabrica.newDocumentBuilder()
                    .parse(Path.of(rutaArchivo).toFile());

            documento.getDocumentElement().normalize();

            System.out.println("\n--- IMPORTACION XML ---");
            System.out.println("Elemento principal: " +
                    documento.getDocumentElement().getNodeName());

            mostrarNodos(documento.getDocumentElement().getChildNodes());

            System.out.println("Importacion XML completada.");

        } catch (Exception e) {
            System.out.println("Error al leer el archivo XML: " + e.getMessage());
        }
    }

    private void mostrarNodos(NodeList nodos) {
        for (int i = 0; i < nodos.getLength(); i++) {
            Node nodo = nodos.item(i);

            if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                System.out.println(nodo.getNodeName() + ": " +
                        nodo.getTextContent().trim());
            }
        }
    }
}