package TEMA2.SimulacionCorregida.Controller;

import java.util.List;

import TEMA2.Simulacion.Models.Propietario;
import TEMA2.SimulacionCorregida.Models.Mascota;
import TEMA2.SimulacionCorregida.Repository.IRepositorioMascotas;
import TEMA2.SimulacionCorregida.Repository.RepositorioMascotas;
import TEMA2.SimulacionCorregida.Service.IServicioMascotas;
import TEMA2.SimulacionCorregida.Service.ServicioMascotas;

public class GestionaVeterinario {
    private static final String RUTA = "src/main/resources/veterinaria.xml";

    public static void main(String[] args) {
        IRepositorioMascotas repositorio = new RepositorioMascotas(RUTA);
        IServicioMascotas servicio = new ServicioMascotas(repositorio);

        // 1. Leer las mascotas existentes.
        List<Mascota> mascotas = servicio.obtenerMascotas();
        System.out.println("Mascotas leídas:");
        mascotas.forEach(System.out::println);

        // 2. Intentar guardar una mascota nueva.
        Mascota nueva = new Mascota(100, "Luna", EspecieMascota.GATO,
                new Propietario("Ana Pérez"));
        servicio.agregarMascota(nueva);

        // 3. Probar un ID duplicado: debe rechazarse y no sobrescribir el XML.
        Mascota duplicada = new Mascota(100, "Toby", EspecieMascota.PERRO,
                new Propietario("Luis García"));
        servicio.agregarMascota(duplicada);

        System.out.println("Mascotas al finalizar:");
        servicio.obtenerMascotas().forEach(System.out::println);
    }
}
