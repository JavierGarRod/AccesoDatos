package TEMA2.SimulacionCorregida.Service;

import java.util.List;
import TEMA2.Simulacion.Exception.VeterinariaException;
import TEMA2.Simulacion.Models.Mascota;

public interface IServicioMascotas {
    List<Mascota> obtenerMascotas();
    void agregarMascota(Mascota mascota);
    boolean validarNombreYPropietario(Mascota mascota) throws VeterinariaException;
}
