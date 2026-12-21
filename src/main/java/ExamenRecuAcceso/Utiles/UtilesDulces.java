package ExamenRecuAcceso.Utiles;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import ExamenRecuAcceso.Controller.GestionaDulces;
import ExamenRecuAcceso.Models.Alumno;
import ExamenRecuAcceso.Models.EstadoPedido;
import ExamenRecuAcceso.Models.Pedido;
import ExamenRecuAcceso.Models.Producto;
import ExamenRecuAcceso.Repository.RepositorioDulces;

public class UtilesDulces {
	private static Logger logger = Logger.getLogger(UtilesDulces.class.getName());
	GestionaDulces ruta=new GestionaDulces();

	//LECTURA DE XML
	
	//METODO QUE RECIBE UN NOMBRE DE UN FICHERO, LO LEE Y DEVUELVE EL DOCUMENTO DOM
	public Document getDocumentFromXML(String nombreFichero) {
		// 1. Crear el analizador DOM
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder;
        // 2. Leer el fichero XML
        Document doc = null;
        
        try {
        	builder=factory.newDocumentBuilder();
        	String nombreFicheroC=ruta.RUTA_RESOURCES+"/"+nombreFichero;
        	nombreFicheroC ="C:\\Users\\profesor\\Desktop\\ExamenAccesoDatos\\ExamenRecuAcceso\\src\\main\\resources\\pedidos.xml";
        	File fichero=  new File(nombreFicheroC);
        	doc=builder.parse(fichero);
        	
        }catch (ParserConfigurationException e) {
        	e.printStackTrace();
        	
		} catch (SAXException e) {
			e.printStackTrace();
			
		} catch (IOException e) {
			e.printStackTrace();
			
		}
        
        return doc;
	}
	
	//MÉTODO QUE A PARTIR DE UN ELEMENTO OBTIENE LOS VALORES DE PEDIDO
	public Pedido getPedidoFromElement(Element elemento) {
	    Pedido p = new Pedido();
	    Alumno a=new Alumno();

	    int id  = Integer.parseInt(elemento.getAttribute("id"));
	    
	    String producto ="";
	    if(elemento.getElementsByTagName("producto") !=null 
	    		|| !elemento.getElementsByTagName("producto").toString().toUpperCase().equals(Producto.ALFAJOR)
	    		|| !elemento.getElementsByTagName("producto").toString().toUpperCase().equals(Producto.MANTECADO)
	    		|| !elemento.getElementsByTagName("producto").toString().toUpperCase().equals(Producto.POLVORON)
	    		|| !elemento.getElementsByTagName("producto").toString().toUpperCase().equals(Producto.ROSCO_VINO)
	    		|| !elemento.getElementsByTagName("producto").toString().toUpperCase().equals(Producto.TURRON)) {
	    	
	    	producto=elemento.getElementsByTagName("producto").item(0).getTextContent();
	    }
	    
	    int cajas =0;
	    if(elemento.getElementsByTagName("cajas") != null 
	    		|| Integer.parseInt(elemento.getElementsByTagName("cajas").item(0).getTextContent()) <1){
	    	
	    	cajas=Integer.parseInt(elemento.getElementsByTagName("cajas").item(0).getTextContent());
	    }
	    
	    double precioCaja=0;
	    if(elemento.getElementsByTagName("precioCaja") !=null
	    		|| Integer.parseInt(elemento.getElementsByTagName("precioCaja").item(0).getTextContent()) <0) {
	    	
	    	precioCaja = Double.parseDouble(elemento.getElementsByTagName("precioCaja").item(0).getTextContent());
	    }
	    
	    String estado="";
	    if(elemento.getElementsByTagName("estado") !=null
	    		|| elemento.getElementsByTagName("estado").toString().toUpperCase().equals(EstadoPedido.ENTREGADO)
	    		|| elemento.getElementsByTagName("estado").toString().toUpperCase().equals(EstadoPedido.PAGADO)
	    		|| elemento.getElementsByTagName("estado").toString().toUpperCase().equals(EstadoPedido.PENDIENTE)) {
	    	estado = elemento.getElementsByTagName("estado").item(0).getTextContent();
	    }
	    
	    String cliente="";
	    if(elemento.getElementsByTagName("cliente") !=null) {
	    	cliente = elemento.getElementsByTagName("cliente").item(0).getTextContent();
	    }
	    
	    Element vendedor = (Element) elemento.getElementsByTagName("vendedor").item(0);
	    String nombreVendedor="";
	    if(vendedor.getElementsByTagName("nombre") != null) {
	    	nombreVendedor=vendedor.getElementsByTagName("nombre").item(0).getTextContent();
	    }
	    
	    String cursoVendedor="";
	    if(vendedor.getElementsByTagName("curso") !=null) {
	    	vendedor.getElementsByTagName("curso").item(0).getTextContent();
	    }
	    
	    p.setId(id);
	    p.setProdructo(deStringAProducto(producto));
	    p.setCajas(cajas);
	    p.setPrecioCaja(precioCaja);
	    p.setEstado(deStringAEstado(estado));
	    p.setCliete(cliente);
	    a.setNombre(nombreVendedor);
	    a.setCurso(cursoVendedor);
	    p.setVendedor(a);
	    
	    return p;
	}
	
	//MÉTODO QUE DEVUELVE UNA LISTA CON TODO EL CONTENIDO DE LOS ELEMENTOS PEDIDO DEL XML
	public List<Pedido> leerPedidosDesdeXML(Element raiz) {
	    // 1. Todos los elementos <empleado> que cuelgan de la raíz
	    NodeList listaNodos = raiz.getElementsByTagName("pedido");
	    // 2. Colección donde guardaremos los objetos
	    List<Pedido> pedidos = new ArrayList<Pedido>();
	    // 3. Recorremos la lista de nodos
	    for (int i = 0; i < listaNodos.getLength(); i++) {
	        Element elementoPedido = (Element) listaNodos.item(i);   // Node → Element
	        // 4. Convertimos el elemento en un objeto Empleado
	        // 5. ...y lo añadimos a la colección
	        pedidos.add(getPedidoFromElement(elementoPedido));
	    }
	    return pedidos;
	}
	
	
	//ESCRITURA DE JSON
	public void escribePedidosJSON(Pedido pedido, String nombreFichero) {
		Gson gson = new GsonBuilder()
		        .setPrettyPrinting()    // Indenta el JSON para que sea legible
		        .create();              // Devuelve el Gson ya configurado
		
	    // toJson convierte el objeto en un String con formato JSON
	    String json = gson.toJson(pedido);

	    // try-with-resources: se cierra el fichero aunque falle la escritura
	    try (FileWriter fichero = new FileWriter(ruta.RUTA_RESOURCES+"/salida"+nombreFichero)) {
	        fichero.write(json); // Volcamos el String al fichero
	    } catch (IOException e) {
	        logger.warning("Error al escribir empleado: " + e.getMessage());
	    }
	}
	
	
	
	
	//MÉTODOS
	public Element getElementoRaiz() {
		Document doc = getDocumentFromXML("pedidos.xml");
		Element raiz = doc.getDocumentElement(); 
		
		return raiz;
	}
	
	public Producto deStringAProducto(String productoString) {
		Producto producto = null;
		switch (productoString) {
		case "POLVORON":
			producto = Producto.POLVORON;
			break;
		
		case "MANTECADO":
			producto = Producto.MANTECADO;
			break;
			
		case "ROSCO_VINO":
			producto = Producto.ROSCO_VINO;
			break;
			
		case "ALFAJOR":
			producto = Producto.ALFAJOR;
			break;
			
		case "TURRON":
			producto = Producto.TURRON;
			break;

		default:
			break;
		}
		
		return producto;
	}
	
	public EstadoPedido deStringAEstado(String estadoString) {
		EstadoPedido estado=null;
		switch (estadoString) {
		case "PENDIENTE":
			estado=EstadoPedido.PENDIENTE;
			break;
		
		case "PAGADO":
			estado=EstadoPedido.PAGADO;
			break;
			
		case "ENTREGADO":
			estado=EstadoPedido.ENTREGADO;
			break;

		default:
			break;
		}
		
		return estado;
	}
}
