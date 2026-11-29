package TEMA2.SimulacionCorregida.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import TEMA2.Simulacion.Exception.VeterinariaException;
import TEMA2.Simulacion.Models.EspecieMascota;
import TEMA2.Simulacion.Models.Mascota;
import TEMA2.Simulacion.Models.Propietario;
import TEMA2.Simulacion.Utiles.UtilesDomXML;

public class RepositorioMascotas implements IRepositorioMascotas {
    private static final Logger LOGGER = Logger.getLogger(RepositorioMascotas.class.getName());
    private final File fichero;

    public RepositorioMascotas(String rutaFichero) { this.fichero = new File(rutaFichero); }

    @Override
    public List<Mascota> findAll() {
        List<Mascota> mascotas = new ArrayList<>();
        try {
            Document doc = UtilesDomXML.leerDocumento(fichero);
            Element raiz = doc.getDocumentElement();
            NodeList nodos = raiz.getElementsByTagName("mascota");

            for (int i = 0; i < nodos.getLength(); i++) {
                Element elemento = (Element) nodos.item(i);
                String idTexto = elemento.getAttribute("id");
                String nombre = textoHijo(elemento, "nombre");
                String especieTexto = elemento.getAttribute("especie");
                String nombrePropietario = textoHijo(elemento, "propietario");
                int id = Integer.parseInt(idTexto);
                EspecieMascota especie = EspecieMascota.valueOf(especieTexto.trim().toUpperCase());
                Mascota mascota = new Mascota(id, nombre, especie, new Propietario(nombrePropietario));

                try {
                    validarRegistro(mascota);
                    mascotas.add(mascota);
                } catch (VeterinariaException ex) {
                    LOGGER.warning("Registro con id " + idTexto + " ignorado: " + ex.getMessage());
                }
            }
        } catch (ParserConfigurationException | SAXException | IOException | RuntimeException ex) {
            LOGGER.log(Level.SEVERE, "Error técnico al leer el XML de mascotas", ex);
        }
        return mascotas;
    }

    private String textoHijo(Element padre, String etiqueta) {
        NodeList lista = padre.getElementsByTagName(etiqueta);
        if (lista.getLength() == 0) return null;
        return lista.item(0).getTextContent().trim();
    }

    private void validarRegistro(Mascota m) throws VeterinariaException {
        if (m.getNombre() == null || m.getNombre().isBlank())
            throw new VeterinariaException("falta el campo nombre");
        if (m.getPropietario() == null || m.getPropietario().getNombre() == null
                || m.getPropietario().getNombre().isBlank())
            throw new VeterinariaException("falta el campo nombre del propietario");
    }

    @Override
    public void save(Mascota m) {
        try {
            Document doc;
            if (fichero.exists()) {
                doc = UtilesDomXML.leerDocumento(fichero);
            } else {
                doc = UtilesDomXML.crearDocumentoVacio();
                doc.appendChild(doc.createElement("clinica"));
            }

            Element raiz = doc.getDocumentElement();
            Element mascota = doc.createElement("mascota");
            mascota.setAttribute("id", String.valueOf(m.getId()));
            mascota.setAttribute("especie", m.getEspecie().name());

            Element nombre = doc.createElement("nombre");
            nombre.setTextContent(m.getNombre());
            mascota.appendChild(nombre);

            Element propietario = doc.createElement("propietario");
            Element nombrePropietario = doc.createElement("nombre");
            nombrePropietario.setTextContent(m.getPropietario().getNombre());
            propietario.appendChild(nombrePropietario);
            mascota.appendChild(propietario);

            raiz.appendChild(mascota);
            UtilesDomXML.escribirDocumento(doc, fichero);
        } catch (ParserConfigurationException | SAXException | IOException | TransformerException ex) {
            LOGGER.log(Level.SEVERE, "Error técnico al guardar la mascota en el XML", ex);
        }
    }
}
