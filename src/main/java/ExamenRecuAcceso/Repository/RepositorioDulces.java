package ExamenRecuAcceso.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import ExamenRecuAcceso.Exceptions.DulcesException;
import ExamenRecuAcceso.Models.EstadoPedido;
import ExamenRecuAcceso.Models.Pedido;
import ExamenRecuAcceso.Models.Producto;
import ExamenRecuAcceso.Utiles.UtilesDulces;


public class RepositorioDulces implements IRepositorioDulces{
	private static Logger logger = Logger.getLogger(RepositorioDulces.class.getName());
	UtilesDulces utiles=new UtilesDulces();

	List<Pedido> repositorioPedidos;
	
	public RepositorioDulces(List<Pedido> repositorioPedidos) {
		super();
		this.repositorioPedidos = findAll();
	}


	@Override
	public List<Pedido> findAll(){
		List<Pedido> pedidos=utiles.leerPedidosDesdeXML(utiles.getElementoRaiz());
		int lugar=1;
		
		for(Pedido p:pedidos) {
			repositorioPedidos.add(p);
		}
			
		lugar++;
		
		return pedidos;
	}
}
