package ExamenRecuAcceso.Controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import java.util.logging.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import ExamenRecuAcceso.Models.EstadoPedido;
import ExamenRecuAcceso.Models.Pedido;
import ExamenRecuAcceso.Repository.RepositorioDulces;
import ExamenRecuAcceso.Service.ServiceDulces;
import ExamenRecuAcceso.Utiles.UtilesDulces;

public class GestionaDulces {
	public static final String RUTA_RESOURCES="scr/main/resources";
	private static Logger logger = Logger.getLogger(GestionaDulces.class.getName());
	
	public static void main(String[] args) {
		File resources=new File(RUTA_RESOURCES);
		UtilesDulces utiles=new UtilesDulces();
		
		
		List<Pedido> pedidos=utiles.leerPedidosDesdeXML(utiles.getElementoRaiz());
		RepositorioDulces repo=new RepositorioDulces(pedidos);
		ServiceDulces service=new ServiceDulces(pedidos);
		
		if(resources.exists() && resources.isDirectory()) {
			logger.info("--- APARTADO 3 findAll() y repositorio ---");
			for (Pedido p:pedidos) {
				logger.info(p.toString());
			}
			
			logger.info("--- APARTADO 4 filtro y ordenación");
			logger.info("-- filtro --");
			List<EstadoPedido> estadoFiltro=service.filtrarPorEstado(EstadoPedido.PAGADO);
			for(EstadoPedido e:estadoFiltro) {
				String estadoString=null;
				
				switch (e) {
				case PENDIENTE:
					estadoString="PENDIENTE";
					break;
				
				case PAGADO:
					estadoString="PAGADO";
					break;
				
				case ENTREGADO:
					estadoString="ENTREGADO";
					break;

				default:
					break;
				}
				
				logger.info(estadoString);
			}
			
			logger.info("--- APARTADO 5 generar JSON ---");
			for(Pedido p:pedidos) {
				utiles.escribePedidosJSON(p, "reparto.json");
			}
			
		}
	}
}
