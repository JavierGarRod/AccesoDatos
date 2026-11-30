package TEMA2.Examen.Repository;

import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import TEMA2.Examen.Models.Sindicato;
import TEMA2.Examen.Models.VotosSindicato;
import TEMA2.Examen.Service.ServicioElecciones;
import TEMA2.Examen.Utiles.UtilesXML;

public class RepositorioElecciones implements IRepositorioElecciones{
	UtilesXML utiles;
	Document doc;
	Element raiz;
	List<VotosSindicato> repoElecciones;
	
	

	public RepositorioElecciones() {
		super();
		this.utiles = new UtilesXML();
		this.doc = utiles.getDocumentFromXML("votos.xml"); //Leo fichero y construyo Document
		this.raiz = doc.getDocumentElement(); //Devuelve el elemento raiz del doc
		this.repoElecciones = utiles.leerTodosRecuentosVotos(raiz);
	}


	
	@Override
	public void registrarRecuentoVotos(VotosSindicato recuento) {
		ServicioElecciones servicio=new ServicioElecciones();
		boolean valido=servicio.validarVoto(recuento);
		
		if(valido) {
			repoElecciones.add(recuento);
		}
		
	}

	@Override
	public List<VotosSindicato> votosPorSindicato(Sindicato sindicato) {
		List<VotosSindicato> votosPorSindicato=new ArrayList<VotosSindicato>();
		int i=0;
		
		while(i<repoElecciones.size()) {
			VotosSindicato voto=repoElecciones.get(i);
			if(voto.getSindicato().equals(sindicato)) {
				votosPorSindicato.add(voto);
			}
			
			i++;
		}
		
		return votosPorSindicato;
	}

	@Override
	public void corregirRecuentoVotos(String codigoCole, Sindicato sindicato, int numVotos) {
		for(VotosSindicato voto: repoElecciones) {
			if(voto.getColegio().equals(codigoCole) && voto.getSindicato().equals(sindicato)) {
				voto.setNumVotos(numVotos);
			}
		}
	}

	@Override
	public void eliminarRecuentoVoto(String codigoCole, Sindicato sindicato) {
		for(VotosSindicato voto: repoElecciones) {
			if(voto.getColegio().equals(codigoCole) && voto.getSindicato().equals(sindicato)) {
				repoElecciones.remove(voto);
			}
		}
		
	}



	@Override
	public String toString() {
		return "RepositorioElecciones [repoElecciones=" + repoElecciones + "]";
	}
}
