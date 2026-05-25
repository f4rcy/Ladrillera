package Controlador;

import Modelo.*;
import javax.swing.JOptionPane;

/**
 * Controlador de Ventas.
 * Valida stock antes de vender y gestiona el CRUD de ventas.
 */
public class ControladorVenta {

    private Inventario inventario;

    public ControladorVenta(Inventario inventario) {
        this.inventario = inventario;
    }

    /** Registra una nueva venta validando stock disponible. */
    public boolean registrarVenta(String fecha, Ladrillo ladrillo,
            String cantStr, String precioStr) {
        try {
            if (fecha.isEmpty())
                throw new IllegalArgumentException("La fecha es obligatoria.");
            if (ladrillo == null)
                throw new IllegalArgumentException("Debe seleccionar un tipo de ladrillo.");

            int cantidad;
            double precio;
            try {
                cantidad = Integer.parseInt(cantStr);
                precio   = Double.parseDouble(precioStr);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Cantidad y precio deben ser números válidos.");
            }

            if (cantidad <= 0)
                throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
            if (precio <= 0)
                throw new IllegalArgumentException("El precio debe ser mayor a 0.");

            // El controlador valida el stock (no la vista)
            int stock = inventario.obtenerStock(ladrillo);
            if (cantidad > stock)
                throw new IllegalArgumentException(
                        "Stock insuficiente.\nDisponible: "
                        + stock + " unidades de " + ladrillo.getNombre());

            int id = inventario.getVentas().size() + 1;
            inventario.agregarVenta(new Venta(id, fecha, ladrillo, cantidad, precio));

            JOptionPane.showMessageDialog(null,
                    "Venta registrada con éxito.\nIngreso: $"
                    + String.format("%.2f", cantidad * precio),
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /** Elimina una venta por su ID. */
    public boolean eliminarVenta(int id) {
        try {
            for (Venta v : inventario.getVentas()) {
                if (v.getIdVenta() == id) {
                    inventario.getVentas().remove(v);
                    JOptionPane.showMessageDialog(null,
                            "Venta eliminada con éxito.",
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }
            }
            throw new IllegalArgumentException("No se encontró la venta con ID " + id + ".");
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
