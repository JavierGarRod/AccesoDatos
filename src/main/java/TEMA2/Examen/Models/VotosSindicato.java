package TEMA2.Examen.Models;

import java.util.Objects;

public class VotosSindicato {
	private ColegioElectoral colegio;
	private Sindicato sindicato;
	private int numVotos;
	
	//CONSTRUCTOR
	public VotosSindicato(ColegioElectoral colegio, Sindicato sindicato, int numVotos) {
		super();
		this.colegio = colegio;
		this.sindicato = sindicato;
		this.numVotos = numVotos;
	}

	public VotosSindicato() {
		super();
	}

	//GETTERS AND SETTERS
	public ColegioElectoral getColegio() {
		return colegio;
	}

	public void setColegio(ColegioElectoral colegio) {
		this.colegio = colegio;
	}

	public Sindicato getSindicato() {
		return sindicato;
	}

	public void setSindicato(Sindicato sindicato) {
		this.sindicato = sindicato;
	}

	public int getNumVotos() {
		return numVotos;
	}

	public void setNumVotos(int numVotos) {
		this.numVotos = numVotos;
	}

	//EQUALS() Y HASCODE() DE COLEGIO Y SINDICATO
	@Override
	public int hashCode() {
		return Objects.hash(colegio, sindicato);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VotosSindicato other = (VotosSindicato) obj;
		return Objects.equals(colegio, other.colegio) && sindicato == other.sindicato;
	}

	//TOSTRING()
	@Override
	public String toString() {
		return "VotosSindicato ["+ colegio +", localidad: "+ colegio.getLocalidad() + ", sindicato=" + sindicato + ", numVotos=" + numVotos + "]";
	}
	
	
	
}
