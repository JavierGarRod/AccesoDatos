package ResumenT1y2.TEMA2Xml.Utilidades;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

public class UtilesXml {
	private static final Logger logger = Logger.getLogger(UtilesXml.class.getName());
	public static final String RUTA_RESOURCES="";
	//Lectura de XML
	private Libro getLibroFromElement(Element elemento){
		Libro e = new Libro();
		
		String nombre = elemento.getElementsByTagName("nombreApellido").item(0).getTextContent();
		int edad = Integer.parseInt(elemento.getElementsByTagName("edad").item(0).getTextContent());
		String empresa = elemento.getElementsByTagName("empresa").item(0).getTextContent();
		String id = elemento.getAttribute("identificador");
		
		// La etiqueta empleado tiene el atributo identificador
		e.setEdad(edad);
		e.setNombreApellido(nombre);
		e.setIdentificador(id);
		e.setEmpresa(empresa);
		
		return e;

	}

	private List<Libro> leerLibrosDesdeXML(Element raiz) { //Desde libros
	    // 1. Obtener todos los elementos <libro>
	    NodeList listaNodos = raiz.getElementsByTagName("libro");
	    // 2. Crear la colección de libros
	    List<Libro> libros = new ArrayList<Libro>();
	    // 3. Recorrer los elementos <libro>
	    for (int i = 0; i < listaNodos.getLength(); i++) {
	        Element elementoLibro = (Element) listaNodos.item(i);
	        // 4. Convertir el elemento en un objeto Libro
	        Libro libro = fromElement2Libro(elementoLibro);
	        // 5. Añadir el libro a la colección
	        libros.add(libro);
	    }
	    
	    return libros;
	}
	
	//Escritura de XML
	public void escribeEmpleadoEnXML(String nombreFichero, Empleado e) {
		try {
			Document documento = this.construyoObjetoDocumento("empleado");
			// Recupero la raíz del documento
			Element raiz = documento.getDocumentElement();
			agregaEmpleadoADocumento(documento, raiz, e);
			escribeDocumentoEnFichero(documento, nombreFichero);
		} catch (ParserConfigurationException e1) {
			logger.error(e1.getMessage());
		} catch (TransformerException e1) {
			logger.error(e1.getMessage());
		}
	}
	
	private Document construyoObjetoDocumento(String nombreRaiz) throws ParserConfigurationException {
		Document documento = null;
		DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factoria.newDocumentBuilder();
		DOMImplementation implementacion = builder.getDOMImplementation();
		documento = implementacion.createDocument(null, nombreRaiz, null);
		// Primer parámetro uri: si null no está validado por ninguna ruta
		// segundo parámetro: nombre fichero
		// tercer parámetro: document type Por defecto null  Permite asociar DTD
		return documento;
	}

	private void agregaEmpleadoADocumento(Document documento,Element padre,  Empleado e) {
		// Para cada una de los atributos de persona, creo un elemento hijo
		Element nombre = this.creaElemento("nombreApellido", e.getNombreApellido(), padre, documento);
		Element edad = this.creaElemento("edad", Integer.toString(e.getEdad()), padre, documento);
		Element empresa = this.creaElemento("empresa", e.getEmpresa(), padre, documento);
		// El identificador lo vamos a crear como un atributo de la etiqueta empleado
		padre.setAttribute("identificador", e.getIdentificador());
	}

	private Element creaElemento(String nombreElemento, String valorElemento, Element padre, Document documento) {
		Element elemento = documento.createElement(nombreElemento);
		Text texto = documento.createTextNode(valorElemento);
		padre.appendChild(elemento);// Se lo asigno a su padre como Hijo
		elemento.appendChild(texto);// Cargo el elemento con el valor
		return elemento;
	}

	private void escribeDocumentoEnFichero(Document documento, String nombreFichero) throws TransformerException {
		// clases necesarias finalizar la creación del archivo XML
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer;
		transformer = transformerFactory.newTransformer();
		DOMSource source = new DOMSource(documento);
		StreamResult resultado = new StreamResult(new File(this.RUTA_RESOURCES + nombreFichero));
		transformer.transform(source, resultado);
	}
	
	public void escribeEmpleadosEnXML(String nombreFichero, List<Empleado> empleados) {
		try {
			Document documento = this.construyoObjetoDocumento("empleados");
			for(Empleado e : empleados)
			{
				Element elemento = this.creaElemento("empleado", null, documento.getDocumentElement(), documento);
				agregaEmpleadoADocumento(documento, elemento, e);
			}
			escribeDocumentoEnFichero(documento, nombreFichero);
		} catch (ParserConfigurationException e1) {
			logger.error(e1.getMessage());
		} catch (TransformerException e1) {
			logger.error(e1.getMessage());
		}
	}
}
