package ExamenRecuAcceso.Repository;

import java.util.List;

import ExamenRecuAcceso.Exceptions.DulcesException;
import ExamenRecuAcceso.Models.Pedido;

public interface IRepositorioDulces {
	public List<Pedido> findAll() throws DulcesException;
}
