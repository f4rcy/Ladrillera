package Modelo;

/**
 * Clase abstracta que representa un ladrillo genérico.
 * Las subclases concretas implementan los métodos abstractos.
 */
public abstract class Ladrillo {

    private int codigo;
    private String nombre;
    private double costoBase;
    private double factorPrecio;

    public Ladrillo(int codigo, String nombre, double costoBase, double factorPrecio) {
        this.codigo = codigo;
        this.nombre = nombre;
        setCostoBase(costoBase);
        setFactorPrecio(factorPrecio);
    }

    // ── GETTERS / SETTERS ──────────────────────────────────
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getCostoBase() { return costoBase; }
    public void setCostoBase(double costoBase) {
        if (costoBase <= 0)
            throw new IllegalArgumentException("El costo base debe ser mayor a 0.");
        this.costoBase = costoBase;
    }

    public double getFactorPrecio() { return factorPrecio; }
    public void setFactorPrecio(double factorPrecio) {
        if (factorPrecio < 1.0)
            throw new IllegalArgumentException("El factor debe ser >= 1.0.");
        this.factorPrecio = factorPrecio;
    }

    // ── MÉTODOS ABSTRACTOS ─────────────────────────────────
    public abstract double calcularCostoProduccion(int cantidad, int defectuosos);
    public abstract double calcularPrecioSugerido();
    public abstract String getInformacion();

    /** toString() para que los JComboBox muestren el nombre del ladrillo */
    @Override
    public String toString() {
        return nombre;
    }
}
