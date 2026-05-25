package Vista;

import Controlador.ControladorProduccion;
import Modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelProduccion extends JPanel {

    private ControladorProduccion controlador;
    private JTextField txtFecha, txtCantidadProducida, txtCantidadDefectuosos;
    private JComboBox<Operario> cmbOperario;
    private JComboBox<Ladrillo> cmbLadrillo;
    private JComboBox<Horno>    cmbHorno;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnGuardar, btnListar, btnRefrescar, btnEliminar, btnLimpiar;

    public PanelProduccion(ControladorProduccion controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setBackground(Tema.BEIGE_FONDO);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── FORMULARIO ────────────────────────────────────
        JPanel formulario = new JPanel(new GridLayout(6, 2, 8, 8));
        Tema.estilizarFormulario(formulario, "Datos de Producción");

        formulario.add(etiqueta("Fecha (dd/MM/yyyy):")); txtFecha = new JTextField(); formulario.add(txtFecha);
        formulario.add(etiqueta("Operario:")); cmbOperario = new JComboBox<>(); formulario.add(cmbOperario);
        formulario.add(etiqueta("Tipo de ladrillo:"));
        cmbLadrillo = new JComboBox<>();
        for (Ladrillo l : controlador.getInventario().getTiposLadrillo()) cmbLadrillo.addItem(l);
        formulario.add(cmbLadrillo);
        formulario.add(etiqueta("Horno:")); cmbHorno = new JComboBox<>(); formulario.add(cmbHorno);
        formulario.add(etiqueta("Cantidad producida:")); txtCantidadProducida = new JTextField(); formulario.add(txtCantidadProducida);
        formulario.add(etiqueta("Defectuosos:")); txtCantidadDefectuosos = new JTextField(); formulario.add(txtCantidadDefectuosos);

        add(formulario, BorderLayout.NORTH);

        // ── TABLA ─────────────────────────────────────────
        String[] cols = {"ID","Fecha","Operario","Ladrillo","Horno","Producidos","Defectuosos","Costo Total"};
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
                txtCantidadProducida.setText(modeloTabla.getValueAt(f, 5).toString());
                txtCantidadDefectuosos.setText(modeloTabla.getValueAt(f, 6).toString());
            }
        });
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ── BOTONES ───────────────────────────────────────
        btnGuardar   = Tema.boton("Guardar",           Tema.VERDE_GUARDAR);
        btnListar    = Tema.boton("Listar",            Tema.AZUL_LISTAR);
        btnRefrescar = Tema.boton("Refrescar combos",  Tema.NARANJA_CALIDO);
        btnEliminar  = Tema.boton("Eliminar",          Tema.ROJO_ELIMINAR);
        btnLimpiar   = Tema.boton("Limpiar",           Tema.GRIS_BOTON);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        panelBotones.setBackground(Tema.BEIGE_FONDO);
        panelBotones.add(btnGuardar); panelBotones.add(btnListar);
        panelBotones.add(btnRefrescar); panelBotones.add(btnEliminar); panelBotones.add(btnLimpiar);
        add(panelBotones, BorderLayout.SOUTH);

        // ── EVENTOS ───────────────────────────────────────
        btnGuardar.addActionListener(e -> {
            boolean ok = controlador.registrarProduccion(
                    txtFecha.getText().trim(),
                    (Operario) cmbOperario.getSelectedItem(),
                    (Ladrillo) cmbLadrillo.getSelectedItem(),
                    (Horno)    cmbHorno.getSelectedItem(),
                    txtCantidadProducida.getText().trim(),
                    txtCantidadDefectuosos.getText().trim());
            if (ok) { actualizarTabla(); limpiar(); }
        });
        btnListar.addActionListener(e -> actualizarTabla());
        btnRefrescar.addActionListener(e -> actualizarCombos());
        btnEliminar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { aviso("Seleccione una producción para eliminar."); return; }
            if (confirmar("¿Eliminar esta producción?")) {
                int id = Integer.parseInt(modeloTabla.getValueAt(f, 0).toString());
                controlador.eliminarProduccion(id);
                actualizarTabla(); limpiar();
            }
        });
        btnLimpiar.addActionListener(e -> limpiar());
    }

    public void actualizarCombos() {
        cmbOperario.removeAllItems();
        for (Operario o : controlador.getInventario().getOperarios()) cmbOperario.addItem(o);
        cmbHorno.removeAllItems();
        for (Horno h : controlador.getInventario().getHornos()) cmbHorno.addItem(h);
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Produccion p : controlador.getInventario().getProducciones()) {
            modeloTabla.addRow(new Object[]{
                p.getIdProduccion(), p.getFecha(), p.getOperario().getNombre(),
                p.getTipoLadrillo().getNombre(), p.getHorno().getCodigo(),
                p.getCantidadProducida(), p.getCantidadDefectuosos(),
                String.format("$%.2f", p.getCostoTotal())});
        }
    }

    private void limpiar() {
        txtFecha.setText(""); txtCantidadProducida.setText(""); txtCantidadDefectuosos.setText("");
        tabla.clearSelection();
    }
    private JLabel etiqueta(String t) { JLabel l = new JLabel(t); l.setFont(Tema.FUENTE_NEGRITA); l.setForeground(Tema.TEXTO_OSCURO); return l; }
    private void aviso(String m) { JOptionPane.showMessageDialog(this, m, "Advertencia", JOptionPane.WARNING_MESSAGE); }
    private boolean confirmar(String m) { return JOptionPane.showConfirmDialog(this, m, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION; }
}
