package TEMA2.Examen.Repository;

import java.util.List;
import org.w3c.dom.Element;

import TEMA2.Examen.Models.ColegioElectoral;
import TEMA2.Examen.Models.Sindicato;
import TEMA2.Examen.Models.VotosSindicato;

public interface IRepositorioElecciones {
	
	public void registrarRecuentoVotos(VotosSindicato recuento);
	
	public List<VotosSindicato> votosPorSindicato (Sindicato sindicato);
	
	public void corregirRecuentoVotos(String codigoCole, Sindicato sindicato, int numVotos);
	
	public void eliminarRecuentoVoto(String codigoCole, Sindicato sindicato);
}
