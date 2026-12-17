package TEMA3.boletin1.Ej1.Models;

import java.util.Objects;

public class Estudiante {
	private int id;
	private String nombre;
	private int edad;
	private String email;
	private Double nota_media;
	static int contador=0;
	
	
	public Estudiante(int id, String nombre, int edad, String email, Double nota_media) {
		super();
		this.id = contador++;
		this.nombre = nombre;
		this.edad = edad;
		this.email = email;
		this.nota_media = nota_media;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = contador;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Double getNota_media() {
		return nota_media;
	}


	public void setNota_media(Double nota_media) {
		this.nota_media = nota_media;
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
		Estudiante other = (Estudiante) obj;
		return id == other.id;
	}


	@Override
	public String toString() {
		return "Estudiante [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", email=" + email + ", nota_media="
				+ nota_media + "]";
	}
}
