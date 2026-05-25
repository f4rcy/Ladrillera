
package Modelo;

import java.util.ArrayList;

public class Inventario {

    private ArrayList<Ladrillo> tiposLadrillo;
    private ArrayList<Operario> operarios;
    private ArrayList<Horno> hornos;
    private ArrayList<Produccion> producciones;
    private ArrayList<Venta> ventas;

    public Inventario() {
        tiposLadrillo = new ArrayList<>();
        operarios = new ArrayList<>();
        hornos = new ArrayList<>();
        producciones = new ArrayList<>();
        ventas = new ArrayList<>();

        // Se agregan los 3 tipos de ladrillo por defecto
        tiposLadrillo.add(new LadrilloMacizo());
        tiposLadrillo.add(new LadrilloHueco());
        tiposLadrillo.add(new LadrilloBloque());
    }

    // ── AGREGAR ──────────────────────────────────────────
    public void agregarOperario(Operario o) {
        operarios.add(o);
    }

    public void agregarHorno(Horno h) {
        hornos.add(h);
    }

    public void agregarProduccion(Produccion p) {
        producciones.add(p);
    }

    public void agregarVenta(Venta v) {
        ventas.add(v);
    }

    // ── STOCK ─────────────────────────────────────────────

    public int obtenerStock(Ladrillo tipo) {
        int totalProducidos = 0;
        int totalDefectuosos = 0;
        int totalVendidos = 0;

        for (Produccion p : producciones) {
            if (p.getTipoLadrillo().getCodigo() == tipo.getCodigo()) { // compara por código int
                totalProducidos += p.getCantidadProducida();
                totalDefectuosos += p.getCantidadDefectuosos();
            }
        }
        for (Venta v : ventas) {
            if (v.getTipoLadrillo().getCodigo() == tipo.getCodigo()) {
                totalVendidos += v.getCantidadVendida();
            }
        }
        return (totalProducidos - totalDefectuosos) - totalVendidos;
    }

    
    
    // ── ESTADÍSTICAS ──────────────────────────────────────
    public int obtenerTotalProducidoPorTipo(Ladrillo tipo) {
    int total = 0;
    for (Produccion p : producciones) {
        if (p.getTipoLadrillo().getCodigo() == tipo.getCodigo()) { // ← cambia esto
            total += p.getCantidadProducida();
        }
    }
    return total;
    }

    public int obtenerTotalDefectuososPorTipo(Ladrillo tipo) {
        int total = 0;
        for (Produccion p : producciones) {
            if (p.getTipoLadrillo().getCodigo() == tipo.getCodigo()) { // ← cambia esto
                total += p.getCantidadDefectuosos();
            }
        }
        return total;
    }

    public int obtenerTotalVendidoPorTipo(Ladrillo tipo) {
        int total = 0;
        for (Venta v : ventas) {
            if (v.getTipoLadrillo().getCodigo() == tipo.getCodigo()) { // ← cambia esto
                total += v.getCantidadVendida();
            }
        }
        return total;
    }

    // ── GETTERS DE LISTAS ─────────────────────────────────
    public ArrayList<Ladrillo> getTiposLadrillo() { 
        return tiposLadrillo; 
    }
    public ArrayList<Operario> getOperarios() { 
        return operarios; 
    }
    public ArrayList<Horno> getHornos() { 
        return hornos; 
    }
    public ArrayList<Produccion> getProducciones() { 
        return producciones; 
    }
    public ArrayList<Venta> getVentas() { 
        return ventas; 
    }


 public double obtenerCostoTotalProduccion() {
        double total = 0;
        for (Produccion p : producciones) {
            total += p.getCostoTotal();
        }
        return total;
    }

    public double obtenerIngresoTotalVentas() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.getIngreso();
        }
        return total;
    }

    public double obtenerUtilidadNeta() {
        return obtenerIngresoTotalVentas() - obtenerCostoTotalProduccion();
    }

}