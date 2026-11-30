package TEMA2.Examen.Service;

import TEMA2.Examen.Models.ColegioElectoral;
import TEMA2.Examen.Models.VotosSindicato;

public interface IServicioElecciones {
	public boolean validarVoto (VotosSindicato votos);
}
