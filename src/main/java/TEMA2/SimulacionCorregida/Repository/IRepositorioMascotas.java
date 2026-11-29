package TEMA2.SimulacionCorregida.Repository;

import java.util.List;
import TEMA2.Simulacion.Models.Mascota;

public interface IRepositorioMascotas {
    List<Mascota> findAll();
    void save(Mascota mascota);
}
