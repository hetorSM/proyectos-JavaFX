package org.example.listatareastodolist;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;

import java.io.File;
import java.util.ArrayList;

public class ArchivoXML {
    public static void exportar(ArrayList<Tarea> listaPersonas, File file) {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        Document documento = null;
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            DOMImplementation dom = builder.getDOMImplementation();
            documento = dom.createDocument(null, "xml", null);

            Element raiz = documento.createElement("Tareas");
            documento.getDocumentElement().appendChild(raiz);

            Element nodoTarea = null, nodoDatos = null;
            Text texto = null;
            for (Tarea tareaGuardar : listaPersonas) {
                nodoTarea = documento.createElement("tarea");
                raiz.appendChild(nodoTarea);

                nodoDatos = documento.createElement("estado");
                nodoTarea.appendChild(nodoDatos);

                texto = documento.createTextNode(tareaGuardar.getEstado());
                nodoDatos.appendChild(texto);

                nodoDatos = documento.createElement("tareaTexto");
                nodoTarea.appendChild(nodoDatos);

                texto = documento.createTextNode(tareaGuardar.getTareaTexto());
                nodoDatos.appendChild(texto);
            }

            Source source = new DOMSource(documento);
            Result resultado = new StreamResult(file); //new File("archivo.xml"));

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(source, resultado);

        } catch (Exception e) {
            e.printStackTrace();
            Dialogos.errorDialog("ERROR", "Error en la exportacion del archivo XML",
                    "Error. Tipo de error: " + e.getClass().getSimpleName() + "\nMensage: " + e.getMessage()
                            + "\nInformacion: " + e.toString(), e);
        }
    }

    public static ArrayList<Tarea> importar(File file) {
        ArrayList<Tarea> tareasArrayList = new ArrayList<>();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        Document documento = null;
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            documento = builder.parse(file); //new File("archivo.xml"));
            Tarea tarea;
            NodeList nodeList = documento.getElementsByTagName("Tareas");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Node persona = nodeList.item(i);
                Element elemento = (Element) persona;
                tarea = new Tarea();
                tarea.setEstado(elemento.getElementsByTagName("estado").item(0).
                        getChildNodes().item(0).getNodeValue());
                tarea.setTareaTexto(elemento.getElementsByTagName("tareaTexto").item(0).
                        getChildNodes().item(0).getNodeValue());
                tareasArrayList.add(tarea);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Dialogos.errorDialog("ERROR", "Error en la importacion del archivo XML",
                    "Error. Tipo de error: " + e.getClass().getSimpleName() + "\nMensage: " + e.getMessage()
                            + "\nInformacion: " + e.toString(), e);
        }
        return tareasArrayList;
    }
}
