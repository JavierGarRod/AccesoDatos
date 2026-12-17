package TEMA3.boletin1.Ej1.Models;

import java.util.Objects;

public class Scores {
	private int id;
	private String tipo;
	private Double puntacion;
	private Estudiante estudiante_id;
	static int contador=0;
	
	
	public Scores(int id, String tipo, Double puntacion, Estudiante estudiante_id) {
		super();
		this.id = contador++;
		this.tipo = tipo;
		this.puntacion = puntacion;
		this.estudiante_id = estudiante_id;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = contador;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Double getPuntacion() {
		return puntacion;
	}

	public void setPuntacion(Double puntacion) {
		this.puntacion = puntacion;
	}

	public Estudiante getEstudiante_id() {
		return estudiante_id;
	}

	public void setEstudiante_id(Estudiante estudiante_id) {
		this.estudiante_id = estudiante_id;
	}


	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(id));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Scores other = (Scores) obj;
		return id == other.id;
	}


	@Override
	public String toString() {
		return "Scores [id=" + id + ", tipo=" + tipo + ", puntacion=" + puntacion + ", estudiante_id=" + estudiante_id
				+ "]";
	}
}
