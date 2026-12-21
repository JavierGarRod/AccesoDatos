package ExamenRecuAcceso.Service;

import java.util.ArrayList;
import java.util.List;

import ExamenRecuAcceso.Models.EstadoPedido;
import ExamenRecuAcceso.Models.Pedido;
import ExamenRecuAcceso.Utiles.UtilesDulces;

public class ServiceDulces implements IServiceDulces{
	UtilesDulces utiles=new UtilesDulces();
	
	List<Pedido> repositorioPedidos;
	
	public ServiceDulces(List<Pedido> repositorioPedidos) {
		super();
		this.repositorioPedidos = utiles.leerPedidosDesdeXML(utiles.getElementoRaiz());
	}
	
	@Override
	public List<EstadoPedido> filtrarPorEstado(EstadoPedido estadoFiltro) {
		List<EstadoPedido> estados=new ArrayList<EstadoPedido>();
		
		for (Pedido p:repositorioPedidos) {
			if(p.getEstado().equals(estadoFiltro)) {
				estados.add(p.getEstado());
			}
		}
		
		return estados;
	}

	@Override
	public void ordenarPorImporte(List<Pedido> pedidos) {
		// TODO Auto-generated method stub
		
	}
	
	
	
}
