package TEMA2.Examen.Utiles;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import TEMA2.Examen.Models.ColegioElectoral;
import TEMA2.Examen.Models.Sindicato;
import TEMA2.Examen.Models.VotosSindicato;

public class UtilesXML {
	public static final String RUTA="src/main/resources/";
	
	//METODO QUE RECIBE UN NOMBRE DE UN FICHERO, LO LEE Y DEVUELVE EL DOCUMENTO DOM
	public Document getDocumentFromXML(String nombreFichero) {
		// 1. Crear el analizador DOM
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder;
        // 2. Leer el fichero XML
        Document doc = null;
        
        try {
        	builder=factory.newDocumentBuilder();
        	
        	doc=builder.parse(new File(RUTA+nombreFichero));
        	
        }catch (ParserConfigurationException e) {
        	e.printStackTrace();
        	
		} catch (SAXException e) {
			e.printStackTrace();
			
		} catch (IOException e) {
			e.printStackTrace();
			
		}
        
        return doc;
	}
	
	//METODO QUE RECIBE UN ELEMENTO VotosSindicato Y DEVUELVE UN VotosSindicato
	public VotosSindicato fromElement2VotosSindicato(Element raiz) {
		Attr sindicatoElement = raiz.getAttributeNode("sindicato");
		Element colegioElement = (Element) raiz.getElementsByTagName("colegio").item(0);
		Attr colegioCodigoElement = colegioElement.getAttributeNode("codigo");
		Element colegioNombreElement = (Element) colegioElement.getElementsByTagName("nombre").item(0);
		Element colegioLocalidadElement = (Element) colegioElement.getElementsByTagName("localidad").item(0);
		Element numVotosElement = (Element) raiz.getElementsByTagName("numVotos").item(0);
		
        //Leo del elemento su valor
		String sindicato = sindicatoElement.getTextContent();
		String colegioCodigo=colegioCodigoElement.getTextContent();
		String colegioNombre=colegioNombreElement.getTextContent();
		String colegioLocalidad=colegioLocalidadElement.getTextContent();
		int numVotos =(int) Integer.parseInt(numVotosElement.getTextContent());
        
		//Pasar de String a ENUM
		Sindicato sindicatoENUM=null;
		switch (sindicato.toUpperCase()) {
			case "ANPE":
				sindicatoENUM=Sindicato.ANPE;
				break;
			case "CCOO":
				sindicatoENUM=Sindicato.CCOO;
				break;
			case "CGT":
				sindicatoENUM=Sindicato.CGT;
				break;
			case "CSIF":
				sindicatoENUM=Sindicato.CSIF;
				break;
			case "UGT":
				sindicatoENUM=Sindicato.UGT;
				break;
			case "USTEA":
				sindicatoENUM=Sindicato.USTEA;
				break;
			default:
				break;
		}
		
		//Pasar de String a ColegioElectoral
		ColegioElectoral colegioClass=new ColegioElectoral(colegioCodigo, colegioNombre, colegioLocalidad);
		
		
        VotosSindicato voto=new VotosSindicato();
        voto.setSindicato(sindicatoENUM);
        voto.setColegio(colegioClass);
        voto.setNumVotos(numVotos);
        
        return voto;
	}
	
	
	//METODO QUE RECIBE UNA LISTA DE ELEMENTOS LIBROS Y DEVUELVE LOS LIBROS
	public List<VotosSindicato> leerTodosRecuentosVotos(Element VotosSindicatoElement){
		File fichero;
		List<VotosSindicato> votos=new ArrayList<VotosSindicato>();
		
		try {
			fichero=new File(RUTA);
			if(fichero.exists()) {
				NodeList nodosLibro=VotosSindicatoElement.getElementsByTagName("votosSindicato");
				for(int i=0;i<nodosLibro.getLength();i++) {
					VotosSindicato voto=this.fromElement2VotosSindicato((Element) nodosLibro.item(i));
					votos.add(voto);
				}
			}
		}catch (Exception e) {
			e.getMessage();
		}
		
		return votos;
	}
}
