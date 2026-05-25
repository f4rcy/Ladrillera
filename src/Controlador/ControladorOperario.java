package Controlador;

import Modelo.Inventario;
import Modelo.Operario;
import javax.swing.JOptionPane;

public class ControladorOperario {

    private Inventario inventario;

    public ControladorOperario(Inventario inventario) {
        this.inventario = inventario;
    }

    public boolean registrarOperario(String nombre, String cargo) {
        try {
            if (nombre.isEmpty())
                throw new IllegalArgumentException("El nombre es obligatorio.");
            if (cargo.isEmpty())
                throw new IllegalArgumentException("El cargo es obligatorio.");

            for (Operario o : inventario.getOperarios()) {
                if (o.getNombre().equalsIgnoreCase(nombre))
                    throw new IllegalArgumentException("Ya existe un operario con ese nombre.");
            }

            int id = inventario.getOperarios().size() + 1;
            inventario.agregarOperario(new Operario(id, nombre, cargo));

            JOptionPane.showMessageDialog(null,
                    "Operario registrado con éxito. ID: " + id,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Inventario getInventario() {
        return inventario;
    }
    
    public boolean actualizarOperario(int id, String nombre, String cargo) {
    try {
        if (nombre.isEmpty())
            throw new IllegalArgumentException("El nombre es obligatorio.");
        if (cargo.isEmpty())
            throw new IllegalArgumentException("El cargo es obligatorio.");

        for (Operario o : inventario.getOperarios()) {
            if (o.getId() == id) {
                o.setNombre(nombre);
                o.setCargo(cargo);
                JOptionPane.showMessageDialog(null,
                        "Operario actualizado con éxito.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
        }
        throw new IllegalArgumentException("No se encontró el operario.");

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(null,
                ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
}

public boolean eliminarOperario(int id) {
    try {
        for (Operario o : inventario.getOperarios()) {
            if (o.getId() == id) {
                inventario.getOperarios().remove(o);
                JOptionPane.showMessageDialog(null,
                        "Operario eliminado con éxito.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
        }
        throw new IllegalArgumentException("No se encontró el operario.");

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(null,
                ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
}
}