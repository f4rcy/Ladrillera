package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Clase utilitaria con la paleta de colores y estilos del sistema.
 * Centralizar aquí los estilos hace que cambiar el diseño sea fácil.
 */
public class Tema {

    // ── PALETA LADRILLERA ──────────────────────────────────
    public static final Color ROJO_LADRILLO  = new Color(178, 56,  34);   // terracota fuerte
    public static final Color MARRON_OSCURO  = new Color(101, 47,  20);   // marrón profundo
    public static final Color NARANJA_CALIDO = new Color(210, 110, 40);   // naranja cálido
    public static final Color BEIGE_FONDO    = new Color(255, 248, 240);  // fondo general
    public static final Color BEIGE_FILA     = new Color(245, 232, 220);  // fila alternada
    public static final Color GRIS_BOTON     = new Color(120, 110, 105);  // botón neutro
    public static final Color VERDE_GUARDAR  = new Color(60,  130, 70);   // guardar / éxito
    public static final Color AZUL_LISTAR    = new Color(50,  100, 160);  // listar / info
    public static final Color ROJO_ELIMINAR  = new Color(160, 30,  30);   // eliminar / peligro
    public static final Color TEXTO_CLARO    = Color.WHITE;
    public static final Color TEXTO_OSCURO   = new Color(40,  20,  10);

    // ── FUENTES ───────────────────────────────────────────
    public static final Font FUENTE_NORMAL  = new Font("Arial", Font.PLAIN, 12);
    public static final Font FUENTE_NEGRITA = new Font("Arial", Font.BOLD,  12);
    public static final Font FUENTE_TITULO  = new Font("Arial", Font.BOLD,  20);

    // ── FÁBRICA DE BOTONES ESTILIZADOS ────────────────────
    public static JButton boton(String texto, Color fondo) {
        JButton btn = new JButton(texto);
        btn.setBackground(fondo);
        btn.setForeground(TEXTO_CLARO);
        btn.setFont(FUENTE_NEGRITA);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        return btn;
    }

    /** Estiliza un JTable con la paleta del sistema. */
    public static void estilizarTabla(JTable tabla) {
        tabla.setFont(FUENTE_NORMAL);
        tabla.setRowHeight(26);
        tabla.setGridColor(new Color(215, 195, 180));
        tabla.setSelectionBackground(NARANJA_CALIDO);
        tabla.setSelectionForeground(TEXTO_CLARO);
        tabla.setBackground(Color.WHITE);
        tabla.setShowVerticalLines(false);

        // Encabezado de la tabla
        tabla.getTableHeader().setFont(FUENTE_NEGRITA);
        tabla.getTableHeader().setBackground(MARRON_OSCURO);
        tabla.getTableHeader().setForeground(TEXTO_CLARO);
        tabla.getTableHeader().setReorderingAllowed(false);

        // Filas alternadas (blanco / beige)
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : BEIGE_FILA);
                    c.setForeground(TEXTO_OSCURO);
                }
                return c;
            }
        });
    }

    /** Estiliza un JPanel de formulario con borde y fondo del tema. */
    public static void estilizarFormulario(JPanel panel, String titulo) {
        panel.setBackground(BEIGE_FONDO);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ROJO_LADRILLO, 2),
                titulo,
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                FUENTE_NEGRITA,
                ROJO_LADRILLO));
    }

    /** Aplica el fondo beige a un JPanel general. */
    public static void fondoPanel(JPanel panel) {
        panel.setBackground(BEIGE_FONDO);
    }
}
