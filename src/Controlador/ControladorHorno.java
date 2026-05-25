package Controlador;

import Modelo.Horno;
import Modelo.Inventario;
import javax.swing.JOptionPane;

public class ControladorHorno {

    private Inventario inventario;

    public ControladorHorno(Inventario inventario) {
        this.inventario = inventario;
    }

    public boolean registrarHorno(String codigo, String tempStr, String estado) {
        try {
            if (codigo.isEmpty())
                throw new IllegalArgumentException("El código es obligatorio.");
            if (tempStr.isEmpty())
                throw new IllegalArgumentException("La temperatura es obligatoria.");

            int temperatura;
            try {
                temperatura = Integer.parseInt(tempStr);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("La temperatura debe ser un número entero.");
            }

            if (temperatura <= 0)
                throw new IllegalArgumentException("La temperatura debe ser mayor a 0.");

            for (Horno h : inventario.getHornos()) {
                if (h.getCodigo().equalsIgnoreCase(codigo))
                    throw new IllegalArgumentException("Ya existe un horno con ese código.");
            }

            inventario.agregarHorno(new Horno(codigo, temperatura, estado));

            JOptionPane.showMessageDialog(null,
                    "Horno registrado con éxito.",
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
    
    public boolean actualizarHorno(String codigo, String tempStr, String estado) {
    try {
        if (tempStr.isEmpty())
            throw new IllegalArgumentException("La temperatura es obligatoria.");

        int temperatura;
        try {
            temperatura = Integer.parseInt(tempStr);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("La temperatura debe ser un número entero.");
        }

        if (temperatura <= 0)
            throw new IllegalArgumentException("La temperatura debe ser mayor a 0.");

        for (Horno h : inventario.getHornos()) {
            if (h.getCodigo().equalsIgnoreCase(codigo)) {
                h.setTemperaturaMaxima(temperatura);
                h.setEstado(estado);
                JOptionPane.showMessageDialog(null,
                        "Horno actualizado con éxito.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
        }
        throw new IllegalArgumentException("No se encontró el horno.");

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(null,
                ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
}

    public boolean eliminarHorno(String codigo) {
        try {
            for (Horno h : inventario.getHornos()) {
                if (h.getCodigo().equalsIgnoreCase(codigo)) {
                    inventario.getHornos().remove(h);
                    JOptionPane.showMessageDialog(null,
                            "Horno eliminado con éxito.",
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }
            }
            throw new IllegalArgumentException("No se encontró el horno.");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}