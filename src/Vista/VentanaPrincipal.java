package Vista;

import Controlador.*;
import Modelo.Inventario;
import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal del sistema.
 * Solo arma la interfaz y conecta paneles con controladores.
 * NO tiene main() ni lógica de negocio.
 */
public class VentanaPrincipal extends JFrame {

    private Inventario inventario;
    private PanelProduccion panelProduccion;
    private PanelReportes   panelReportes;

    public VentanaPrincipal() {
        inventario = new Inventario();
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de Gestión de Producción de una Ladrillera");
        setSize(980, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Tema.BEIGE_FONDO);

        // ── CABECERA ──────────────────────────────────────
        JPanel panelSuperior = new JPanel(new BorderLayout(15, 0));
        panelSuperior.setBackground(Tema.MARRON_OSCURO);
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // Logo
        ImageIcon iconoOriginal = new ImageIcon(
                getClass().getResource("/imagenes/logo.png"));
        Image imgEscalada = iconoOriginal.getImage()
                .getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imgEscalada));

        // Título
        JLabel lblTitulo = new JLabel(
                "Sistema de Gestión de Producción de una Ladrillera",
                SwingConstants.CENTER);
        lblTitulo.setFont(Tema.FUENTE_TITULO);
        lblTitulo.setForeground(Tema.TEXTO_CLARO);

        // Subtítulo
        JLabel lblSub = new JLabel("Ladrillera El Progreso", SwingConstants.RIGHT);
        lblSub.setFont(new Font("Arial", Font.ITALIC, 13));
        lblSub.setForeground(new Color(220, 190, 170));

        JPanel panelTextos = new JPanel(new BorderLayout());
        panelTextos.setOpaque(false);
        panelTextos.add(lblTitulo, BorderLayout.CENTER);
        panelTextos.add(lblSub,   BorderLayout.SOUTH);

        panelSuperior.add(lblLogo,      BorderLayout.WEST);
        panelSuperior.add(panelTextos,  BorderLayout.CENTER);
        add(panelSuperior, BorderLayout.NORTH);

        // ── CONTROLADORES ─────────────────────────────────
        ControladorOperario   ctrlOperario   = new ControladorOperario(inventario);
        ControladorHorno      ctrlHorno      = new ControladorHorno(inventario);
        ControladorProduccion ctrlProduccion = new ControladorProduccion(inventario);
        ControladorVenta      ctrlVenta      = new ControladorVenta(inventario);
        ControladorReportes   ctrlReportes   = new ControladorReportes(inventario);

        // ── PANELES ───────────────────────────────────────
        PanelOperario panelOperario = new PanelOperario(ctrlOperario);
        PanelHorno    panelHorno    = new PanelHorno(ctrlHorno);
        panelProduccion             = new PanelProduccion(ctrlProduccion);
        PanelVenta    panelVenta    = new PanelVenta(ctrlVenta);
        panelReportes               = new PanelReportes(ctrlReportes);

        // ── PESTAÑAS ──────────────────────────────────────
        JTabbedPane pestanias = new JTabbedPane(JTabbedPane.TOP);
        pestanias.setFont(Tema.FUENTE_NEGRITA);
        pestanias.setBackground(Tema.BEIGE_FONDO);

        pestanias.addTab("👷 Operarios",  panelOperario);
        pestanias.addTab("🔥 Hornos",     panelHorno);
        pestanias.addTab("🧱 Producción", panelProduccion);
        pestanias.addTab("💰 Ventas",     panelVenta);
        pestanias.addTab("📊 Reportes",   panelReportes);

        // Colores de las pestañas
        pestanias.setBackgroundAt(0, Tema.ROJO_LADRILLO);
        pestanias.setBackgroundAt(1, Tema.NARANJA_CALIDO);
        pestanias.setBackgroundAt(2, Tema.MARRON_OSCURO);
        pestanias.setBackgroundAt(3, new Color(60, 130, 70));
        pestanias.setBackgroundAt(4, new Color(50, 100, 160));
        for (int i = 0; i < 5; i++) pestanias.setForegroundAt(i, Color.WHITE);

        add(pestanias, BorderLayout.CENTER);

        // Refrescar combos y reporte al cambiar de pestaña
        pestanias.addChangeListener(e -> {
            if (pestanias.getSelectedComponent() == panelProduccion)
                panelProduccion.actualizarCombos();
            if (pestanias.getSelectedComponent() == panelReportes)
                panelReportes.actualizar();
        });

        // ── BARRA INFERIOR ────────────────────────────────
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Tema.MARRON_OSCURO);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));

        JLabel lblEstudiante = new JLabel("  Sistema de Ladrillera  |  POO - 2026");
        lblEstudiante.setForeground(new Color(220, 190, 170));
        lblEstudiante.setFont(new Font("Arial", Font.ITALIC, 12));

        JButton btnSalir = Tema.boton("Salir", Tema.ROJO_ELIMINAR);
        btnSalir.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(this,
                    "¿Desea cerrar la aplicación?", "Salir",
                    JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) System.exit(0);
        });

        panelInferior.add(lblEstudiante, BorderLayout.CENTER);
        panelInferior.add(btnSalir,      BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);
    }
}
