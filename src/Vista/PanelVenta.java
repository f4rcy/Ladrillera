package Vista;

import Controlador.ControladorVenta;
import Modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelVenta extends JPanel {

    private ControladorVenta controlador;
    private JTextField txtFecha, txtCantidadVendida, txtPrecioUnitario;
    private JComboBox<Ladrillo> cmbLadrillo;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnGuardar, btnListar, btnEliminar, btnLimpiar;

    public PanelVenta(ControladorVenta controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setBackground(Tema.BEIGE_FONDO);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── FORMULARIO ────────────────────────────────────
        JPanel formulario = new JPanel(new GridLayout(4, 2, 8, 8));
        Tema.estilizarFormulario(formulario, "Datos de Venta");

        formulario.add(etiqueta("Fecha (dd/MM/yyyy):")); txtFecha = new JTextField(); formulario.add(txtFecha);
        formulario.add(etiqueta("Tipo de ladrillo:"));
        cmbLadrillo = new JComboBox<>();
        for (Ladrillo l : controlador.getInventario().getTiposLadrillo()) cmbLadrillo.addItem(l);
        formulario.add(cmbLadrillo);
        formulario.add(etiqueta("Cantidad a vender:")); txtCantidadVendida = new JTextField(); formulario.add(txtCantidadVendida);
        formulario.add(etiqueta("Precio unitario ($):")); txtPrecioUnitario = new JTextField(); formulario.add(txtPrecioUnitario);

        add(formulario, BorderLayout.NORTH);

        // ── TABLA ─────────────────────────────────────────
        String[] cols = {"ID","Fecha","Tipo Ladrillo","Cantidad","Precio Unitario","Ingreso Total"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tema.estilizarTabla(tabla);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f >= 0) {
                txtFecha.setText(modeloTabla.getValueAt(f, 1).toString());
                txtCantidadVendida.setText(modeloTabla.getValueAt(f, 3).toString());
                txtPrecioUnitario.setText(
                        modeloTabla.getValueAt(f, 4).toString().replace("$",""));
            }
        });
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ── BOTONES ───────────────────────────────────────
        btnGuardar  = Tema.boton("Guardar",  Tema.VERDE_GUARDAR);
        btnListar   = Tema.boton("Listar",   Tema.AZUL_LISTAR);
        btnEliminar = Tema.boton("Eliminar", Tema.ROJO_ELIMINAR);
        btnLimpiar  = Tema.boton("Limpiar",  Tema.GRIS_BOTON);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        panelBotones.setBackground(Tema.BEIGE_FONDO);
        panelBotones.add(btnGuardar); panelBotones.add(btnListar);
        panelBotones.add(btnEliminar); panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);

        // ── EVENTOS ───────────────────────────────────────
        btnGuardar.addActionListener(e -> {
            boolean ok = controlador.registrarVenta(
                    txtFecha.getText().trim(),
                    (Ladrillo) cmbLadrillo.getSelectedItem(),
                    txtCantidadVendida.getText().trim(),
                    txtPrecioUnitario.getText().trim());
            if (ok) { actualizarTabla(); limpiar(); }
        });
        btnListar.addActionListener(e -> actualizarTabla());
        btnEliminar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { aviso("Seleccione una venta para eliminar."); return; }
            if (confirmar("¿Eliminar esta venta?")) {
                int id = Integer.parseInt(modeloTabla.getValueAt(f, 0).toString());
                controlador.eliminarVenta(id);
                actualizarTabla(); limpiar();
            }
        });
        btnLimpiar.addActionListener(e -> limpiar());
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Venta v : controlador.getInventario().getVentas()) {
            modeloTabla.addRow(new Object[]{
                v.getIdVenta(), v.getFecha(), v.getTipoLadrillo().getNombre(),
                v.getCantidadVendida(),
                String.format("$%.2f", v.getPrecioUnitarioVenta()),
                String.format("$%.2f", v.getIngreso())});
        }
    }

    private void limpiar() {
        txtFecha.setText(""); txtCantidadVendida.setText(""); txtPrecioUnitario.setText("");
        tabla.clearSelection();
    }
    private JLabel etiqueta(String t) { JLabel l = new JLabel(t); l.setFont(Tema.FUENTE_NEGRITA); l.setForeground(Tema.TEXTO_OSCURO); return l; }
    private void aviso(String m) { JOptionPane.showMessageDialog(this, m, "Advertencia", JOptionPane.WARNING_MESSAGE); }
    private boolean confirmar(String m) { return JOptionPane.showConfirmDialog(this, m, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION; }
}
