package Vista;

import Controlador.ControladorReportes;
import javax.swing.*;
import java.awt.*;

public class PanelReportes extends JPanel {

    private ControladorReportes controlador;
    private JTextArea txtReporte;

    public PanelReportes(ControladorReportes controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setBackground(Tema.BEIGE_FONDO);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Área de texto con estilo
        txtReporte = new JTextArea("Presione 'Generar Reporte' para ver las estadísticas.");
        txtReporte.setEditable(false);
        txtReporte.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtReporte.setBackground(new Color(255, 252, 248));
        txtReporte.setForeground(Tema.TEXTO_OSCURO);
        txtReporte.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane scroll = new JScrollPane(txtReporte);
        scroll.setBorder(BorderFactory.createLineBorder(Tema.ROJO_LADRILLO, 2));
        add(scroll, BorderLayout.CENTER);

        // Botón estilizado
        JButton btnGenerar = Tema.boton("📊  Generar Reporte", Tema.ROJO_LADRILLO);
        btnGenerar.setFont(new Font("Arial", Font.BOLD, 14));
        btnGenerar.addActionListener(e ->
            txtReporte.setText(controlador.generarReporte())
        );

        JPanel sur = new JPanel(new FlowLayout(FlowLayout.CENTER));
        sur.setBackground(Tema.BEIGE_FONDO);
        sur.add(btnGenerar);
        add(sur, BorderLayout.SOUTH);
    }

    public void actualizar() {
        txtReporte.setText(controlador.generarReporte());
    }
}
