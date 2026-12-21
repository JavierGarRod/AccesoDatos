package ExamenRecuAcceso.Service;

import java.util.List;

import ExamenRecuAcceso.Models.EstadoPedido;
import ExamenRecuAcceso.Models.Pedido;

public interface IServiceDulces {
	public List<EstadoPedido> filtrarPorEstado(EstadoPedido estadoFiltro);
	
	public void ordenarPorImporte(List<Pedido> pedidos);
}
