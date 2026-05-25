package Vista;

import Controlador.ControladorOperario;
import Modelo.Operario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelOperario extends JPanel {

    private ControladorOperario controlador;
    private JTextField txtId, txtNombre, txtCargo;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnGuardar, btnListar, btnActualizar, btnEliminar, btnLimpiar;

    public PanelOperario(ControladorOperario controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setBackground(Tema.BEIGE_FONDO);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── FORMULARIO ────────────────────────────────────
        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        Tema.estilizarFormulario(formulario, "Datos del Operario");

        formulario.add(etiqueta("ID (automático):"));
        txtId = new JTextField();
        txtId.setEditable(false);
        txtId.setBackground(new Color(235, 225, 215));
        formulario.add(txtId);

        formulario.add(etiqueta("Nombre:"));
        txtNombre = new JTextField();
        formulario.add(txtNombre);

        formulario.add(etiqueta("Cargo:"));
        txtCargo = new JTextField();
        formulario.add(txtCargo);

        add(formulario, BorderLayout.NORTH);

        // ── TABLA ─────────────────────────────────────────
        String[] cols = {"ID", "Nombre", "Cargo"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tema.estilizarTabla(tabla);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f >= 0) {
                txtId.setText(modeloTabla.getValueAt(f, 0).toString());
                txtNombre.setText(modeloTabla.getValueAt(f, 1).toString());
                txtCargo.setText(modeloTabla.getValueAt(f, 2).toString());
            }
        });
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ── BOTONES ───────────────────────────────────────
        btnGuardar    = Tema.boton("Guardar",    Tema.VERDE_GUARDAR);
        btnListar     = Tema.boton("Listar",     Tema.AZUL_LISTAR);
        btnActualizar = Tema.boton("Actualizar", Tema.NARANJA_CALIDO);
        btnEliminar   = Tema.boton("Eliminar",   Tema.ROJO_ELIMINAR);
        btnLimpiar    = Tema.boton("Limpiar",    Tema.GRIS_BOTON);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        panelBotones.setBackground(Tema.BEIGE_FONDO);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnListar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);

        // ── EVENTOS ───────────────────────────────────────
        btnGuardar.addActionListener(e -> {
            boolean ok = controlador.registrarOperario(
                    txtNombre.getText().trim(), txtCargo.getText().trim());
            if (ok) { actualizarTabla(); limpiar(); }
        });

        btnListar.addActionListener(e -> actualizarTabla());

        btnActualizar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { aviso("Seleccione un operario para actualizar."); return; }
            boolean ok = controlador.actualizarOperario(
                    Integer.parseInt(txtId.getText()),
                    txtNombre.getText().trim(),
                    txtCargo.getText().trim());
            if (ok) { actualizarTabla(); limpiar(); }
        });

        btnEliminar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { aviso("Seleccione un operario para eliminar."); return; }
            if (confirmar("¿Eliminar este operario?")) {
                controlador.eliminarOperario(Integer.parseInt(txtId.getText()));
                actualizarTabla(); limpiar();
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Operario o : controlador.getInventario().getOperarios()) {
            modeloTabla.addRow(new Object[]{o.getId(), o.getNombre(), o.getCargo()});
        }
    }

    private void limpiar() {
        txtId.setText(""); txtNombre.setText(""); txtCargo.setText("");
        tabla.clearSelection();
    }
    private JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(Tema.FUENTE_NEGRITA);
        l.setForeground(Tema.TEXTO_OSCURO);
        return l;
    }
    private void aviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
    private boolean confirmar(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
