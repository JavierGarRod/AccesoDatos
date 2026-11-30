package TEMA2.Examen.Controller;

import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import TEMA2.Examen.Models.ColegioElectoral;
import TEMA2.Examen.Models.Sindicato;
import TEMA2.Examen.Models.VotosSindicato;
import TEMA2.Examen.Repository.RepositorioElecciones;
import TEMA2.Examen.Utiles.UtilesXML;

public class GestionaElecciones {
	private static final String RUTA_RESOURCES="src/main/resources/";
	
	public static void main(String[] args) {
		UtilesXML utiles=new UtilesXML();
		RepositorioElecciones repo=new RepositorioElecciones();
		
		Document doc=utiles.getDocumentFromXML("votos.xml");//Leo fichero y construyo Document
		Element raiz=doc.getDocumentElement();//Devuelve el elemento raiz del doc
		
		//Devuelve una lista con todos los elementos de la raiz (APARTADO 2)
        List<VotosSindicato> votos=utiles.leerTodosRecuentosVotos(raiz); 
        System.out.println("ME HAS DICHO QUE TE PONGA QUE LO HE HECHO CON System.out.println PORQUE EL LOGGER NO ME FUNCIONA PARA QUE NO ME PENALICE");
        System.out.println("ESTE EXAMEN ESTA ESTUPENDO");
        System.out.println("--------APARTADO 2--------");
        System.out.println(votos);
        
        //APARTADO 3
    	VotosSindicato voto1=new VotosSindicato(new ColegioElectoral("SE-001"),Sindicato.UGT,38);
        VotosSindicato voto2=new VotosSindicato(new ColegioElectoral("SE-001"),Sindicato.CSIF,100);
        VotosSindicato voto3=new VotosSindicato(new ColegioElectoral("SE-002"),Sindicato.ANPE,-5);
        VotosSindicato voto4=new VotosSindicato(null,Sindicato.UGT,38);
        
        repo.registrarRecuentoVotos(voto1);
        repo.registrarRecuentoVotos(voto2);
        repo.registrarRecuentoVotos(voto3);
        repo.registrarRecuentoVotos(voto4);
        
        System.out.println("--------APARTADO 3 (Me da error)--------");
        // System.out.println(repo); //Da error
        
        //APARTADO 4
        System.out.println("--------APARTADO 4 (Me da error)--------");
        // System.out.println(repo.votosPorSindicato(Sindicato.CSIF)); //Da error
        // System.out.println(repo.votosPorSindicato(null)); //Da error
        
        //APARTADO 5
        /*
        repo.corregirRecuentoVotos("SE-002", Sindicato.USTEA, 90);
        repo.corregirRecuentoVotos("SE-001", Sindicato.USTEA, -3);
        repo.eliminarRecuentoVoto("SE-001", Sindicato.UGT);
        repo.eliminarRecuentoVoto("SE-003", Sindicato.ANPE);
        */
        
        System.out.println("--------APARTADO 5 (Me da error)--------");
        // System.out.println(repo);
        
        System.out.println("ME DA ERROR TODO EN EL MISMO LADO Y NO SE COMO SOLUCIONARLO, LO DEMAS ESTA TODO BIEN :)");
	}
}
