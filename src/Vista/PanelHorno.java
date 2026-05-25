package Vista;

import Controlador.ControladorHorno;
import Modelo.Horno;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelHorno extends JPanel {

    private ControladorHorno controlador;
    private JTextField txtCodigo, txtTemperatura;
    private JComboBox<String> cmbEstado;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnGuardar, btnListar, btnActualizar, btnEliminar, btnLimpiar;

    public PanelHorno(ControladorHorno controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setBackground(Tema.BEIGE_FONDO);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── FORMULARIO ────────────────────────────────────
        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        Tema.estilizarFormulario(formulario, "Datos del Horno");

        formulario.add(etiqueta("Código (ej: H-101):"));
        txtCodigo = new JTextField();
        formulario.add(txtCodigo);

        formulario.add(etiqueta("Temperatura máxima (°C):"));
        txtTemperatura = new JTextField();
        formulario.add(txtTemperatura);

        formulario.add(etiqueta("Estado:"));
        cmbEstado = new JComboBox<>(new String[]{"Disponible", "En uso"});
        formulario.add(cmbEstado);

        add(formulario, BorderLayout.NORTH);

        // ── TABLA ─────────────────────────────────────────
        String[] cols = {"Código", "Temperatura máx (°C)", "Estado"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tema.estilizarTabla(tabla);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f >= 0) {
                txtCodigo.setText(modeloTabla.getValueAt(f, 0).toString());
                txtCodigo.setEditable(false);
                txtTemperatura.setText(modeloTabla.getValueAt(f, 1).toString());
                cmbEstado.setSelectedItem(modeloTabla.getValueAt(f, 2).toString());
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
        panelBotones.add(btnGuardar); panelBotones.add(btnListar);
        panelBotones.add(btnActualizar); panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);

        // ── EVENTOS ───────────────────────────────────────
        btnGuardar.addActionListener(e -> {
            boolean ok = controlador.registrarHorno(
                    txtCodigo.getText().trim(), txtTemperatura.getText().trim(),
                    (String) cmbEstado.getSelectedItem());
            if (ok) { actualizarTabla(); limpiar(); }
        });

        btnListar.addActionListener(e -> actualizarTabla());

        btnActualizar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { aviso("Seleccione un horno para actualizar."); return; }
            boolean ok = controlador.actualizarHorno(
                    txtCodigo.getText().trim(), txtTemperatura.getText().trim(),
                    (String) cmbEstado.getSelectedItem());
            if (ok) { actualizarTabla(); limpiar(); }
        });

        btnEliminar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { aviso("Seleccione un horno para eliminar."); return; }
            if (confirmar("¿Eliminar este horno?")) {
                controlador.eliminarHorno(txtCodigo.getText().trim());
                actualizarTabla(); limpiar();
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Horno h : controlador.getInventario().getHornos()) {
            modeloTabla.addRow(new Object[]{h.getCodigo(), h.getTemperaturaMaxima(), h.getEstado()});
        }
    }

    private void limpiar() {
        txtCodigo.setText(""); txtCodigo.setEditable(true);
        txtTemperatura.setText(""); cmbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }
    private JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto); l.setFont(Tema.FUENTE_NEGRITA);
        l.setForeground(Tema.TEXTO_OSCURO); return l;
    }
    private void aviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
    private boolean confirmar(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
