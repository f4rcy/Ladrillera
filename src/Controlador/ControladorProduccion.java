package Controlador;

import Modelo.*;
import javax.swing.JOptionPane;

/**
 * Controlador de Producción.
 * Gestiona todos los eventos del PanelProduccion.
 */
public class ControladorProduccion {

    private Inventario inventario;

    public ControladorProduccion(Inventario inventario) {
        this.inventario = inventario;
    }

    /** Registra una nueva producción después de validar todos los campos. */
    public boolean registrarProduccion(String fecha, Operario operario,
            Ladrillo ladrillo, Horno horno,
            String cantProdStr, String cantDefStr) {

        if (fecha.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La fecha es obligatoria.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (operario == null) {
            JOptionPane.showMessageDialog(null,
                    "Debe registrar al menos un operario primero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (horno == null) {
            JOptionPane.showMessageDialog(null,
                    "Debe registrar al menos un horno primero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        int cantidadProducida;
        int cantidadDefectuosos;
        try {
            cantidadProducida   = Integer.parseInt(cantProdStr);
            cantidadDefectuosos = Integer.parseInt(cantDefStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "Las cantidades deben ser números enteros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (cantidadProducida <= 0) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad producida debe ser mayor a 0.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (cantidadDefectuosos < 0) {
            JOptionPane.showMessageDialog(null,
                    "Los defectuosos no pueden ser negativos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (cantidadDefectuosos > cantidadProducida) {
            JOptionPane.showMessageDialog(null,
                    "Los defectuosos no pueden superar la cantidad producida.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        int id = inventario.getProducciones().size() + 1;
        Produccion produccion = new Produccion(id, fecha, operario, ladrillo,
                horno, cantidadProducida, cantidadDefectuosos);
        inventario.agregarProduccion(produccion);

        JOptionPane.showMessageDialog(null,
                "Producción registrada con éxito.\n"
                + "Costo total: $" + String.format("%.2f", produccion.getCostoTotal()),
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        return true;
    }

    /** Elimina una producción por su ID. */
    public boolean eliminarProduccion(int id) {
        try {
            for (Produccion p : inventario.getProducciones()) {
                if (p.getIdProduccion() == id) {
                    inventario.getProducciones().remove(p);
                    JOptionPane.showMessageDialog(null,
                            "Producción eliminada con éxito.",
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }
            }
            throw new IllegalArgumentException("No se encontró la producción con ID " + id + ".");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Inventario getInventario() {
        return inventario;
    }
}
