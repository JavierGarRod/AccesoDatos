package TEMA2.SimulacionCorregida.Service;

import java.util.List;
import java.util.logging.Logger;

import TEMA2.SimulacionCorregida.Exception.VeterinariaException;
import TEMA2.SimulacionCorregida.Models.Mascota;
import TEMA2.SimulacionCorregida.Repository.IRepositorioMascotas;

public class ServicioMascotas implements IServicioMascotas {
    private static final Logger LOGGER = Logger.getLogger(ServicioMascotas.class.getName());
    private final IRepositorioMascotas repo;

    public ServicioMascotas(IRepositorioMascotas repo) { this.repo = repo; }

    @Override
    public List<Mascota> obtenerMascotas() { return repo.findAll(); }

    @Override
    public boolean validarNombreYPropietario(Mascota m) throws VeterinariaException {
        if (m == null) throw new VeterinariaException("La mascota no puede ser null");
        if (m.getNombre() == null || m.getNombre().isBlank())
            throw new VeterinariaException("id " + m.getId() + ": falta el campo nombre");
        if (m.getPropietario() == null || m.getPropietario().getNombre() == null
                || m.getPropietario().getNombre().isBlank())
            throw new VeterinariaException("id " + m.getId() + ": falta el campo nombre del propietario");
        return true;
    }

    @Override
    public void agregarMascota(Mascota m) {
        try {
            validarNombreYPropietario(m);
            List<Mascota> existentes = repo.findAll();
            for (Mascota existente : existentes) {
                if (existente.getId() == m.getId())
                    throw new VeterinariaException("Ya existe una mascota con id " + m.getId());
            }
            repo.save(m);
            LOGGER.info("Mascota procesada para guardar: " + m);
        } catch (VeterinariaException ex) {
            LOGGER.warning("No se ha guardado la mascota: " + ex.getMessage());
        }
    }
}
