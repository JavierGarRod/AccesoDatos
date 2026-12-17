package TEMA3.boletin1.Ej1.Models;

import java.util.Objects;

public class Direccion {
	private int id;
	private String calle;
	private String ciudad;
	private String codigo_postal;
	private Estudiante estudiante_id;
	static int contador=0;
	
	
	public Direccion(int id, String calle, String ciudad, String codigo_postal, Estudiante estudiante_id) {
		super();
		this.id = contador++;
		this.calle = calle;
		this.ciudad = ciudad;
		this.codigo_postal = codigo_postal;
		this.estudiante_id = estudiante_id;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = contador;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getCodigo_postal() {
		return codigo_postal;
	}

	public void setCodigo_postal(String codigo_postal) {
		this.codigo_postal = codigo_postal;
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
		Direccion other = (Direccion) obj;
		return id == other.id;
	}


	@Override
	public String toString() {
		return "Direccion [id=" + id + ", calle=" + calle + ", ciudad=" + ciudad + ", codigo_postal=" + codigo_postal
				+ ", estudiante_id=" + estudiante_id + "]";
	}
}
