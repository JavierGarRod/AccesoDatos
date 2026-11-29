package TEMA2.SimulacionCorregida.Models;

import java.util.Objects;

public class Mascota {
    private int id;
    private String nombre;
    private EspecieMascota especie;
    private Propietario propietario;

    public Mascota() { }

    public Mascota(int id, String nombre, EspecieMascota especie, Propietario propietario) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.propietario = propietario;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public EspecieMascota getEspecie() { return especie; }
    public void setEspecie(EspecieMascota especie) { this.especie = especie; }
    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario propietario) { this.propietario = propietario; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Mascota)) return false;
        Mascota otra = (Mascota) obj;
        return id == otra.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Mascota{id=" + id + ", nombre='" + nombre + "', especie=" + especie
                + ", propietario=" + propietario + "}";
    }
}
