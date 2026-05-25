package Controlador;

import Modelo.*;

public class ControladorReportes {

    private Inventario inventario;

    public ControladorReportes(Inventario inventario) {
        this.inventario = inventario;
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("======================================\n");
        sb.append("   REPORTE GENERAL - LADRILLERA\n");
        sb.append("======================================\n\n");

        for (Ladrillo l : inventario.getTiposLadrillo()) {
            int producidos = inventario.obtenerTotalProducidoPorTipo(l);
            int defectuosos = inventario.obtenerTotalDefectuososPorTipo(l);
            int vendidos = inventario.obtenerTotalVendidoPorTipo(l);
            int stock = inventario.obtenerStock(l);
            double porcentaje = producidos > 0 ? (defectuosos * 100.0 / producidos) : 0;

            sb.append("── ").append(l.getNombre().toUpperCase()).append(" ──\n");
            sb.append("  Total producido:   ").append(producidos).append("\n");
            sb.append("  Defectuosos:       ").append(defectuosos)
              .append(String.format(" (%.1f%%)\n", porcentaje));
            sb.append("  Total vendido:     ").append(vendidos).append("\n");
            sb.append("  Stock disponible:  ").append(stock).append("\n\n");
        }

        sb.append("======================================\n");
        sb.append("   RESUMEN FINANCIERO\n");
        sb.append("======================================\n\n");
        sb.append(String.format("  Ingresos totales:  $%.2f\n", inventario.obtenerIngresoTotalVentas()));
        sb.append(String.format("  Costos totales:    $%.2f\n", inventario.obtenerCostoTotalProduccion()));

        double utilidad = inventario.obtenerUtilidadNeta();
        sb.append(String.format("  Utilidad neta:     $%.2f\n", utilidad));
        sb.append(utilidad >= 0 ? "  ✓ Ganancia\n" : "  ✗ Pérdida\n");

        return sb.toString();
    }
}