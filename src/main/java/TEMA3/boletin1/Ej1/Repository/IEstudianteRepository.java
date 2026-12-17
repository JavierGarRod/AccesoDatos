package TEMA3.boletin1.Ej1.Repository;

import java.util.List;

import TEMA3.boletin1.Ej1.Models.Estudiante;

public interface IEstudianteRepository {
	public List<Estudiante> findAll();
}
