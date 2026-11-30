package TEMA2.Examen.Service;

import TEMA2.Examen.Models.ColegioElectoral;
import TEMA2.Examen.Models.Sindicato;
import TEMA2.Examen.Models.VotosSindicato;

public class ServicioElecciones implements IServicioElecciones{

	@Override
	public boolean validarVoto(VotosSindicato votos) {
		boolean esValidoVoto=true;
		try {
			VotosSindicato votosSindicato=votos;
			ColegioElectoral cole=votosSindicato.getColegio();
			Sindicato sindicato=votosSindicato.getSindicato();
			
			if(cole.getCodigo()==null) {
				esValidoVoto=false;
			} else if(votosSindicato.getNumVotos()<0) {
				esValidoVoto=false;
			} else if(sindicato==null) {
				esValidoVoto=false;
			}
		} catch (Exception e) {
			e.getMessage();
		}
		
		
		return esValidoVoto;
	}
}
