
package Modelo;

public class LadrilloMacizo extends Ladrillo{

     public LadrilloMacizo() {
        super(1, "Macizo", 1200, 1.5);
    }

    @Override
    public double calcularCostoProduccion(int cantidad, int defectuosos) {
        int buenos = cantidad - defectuosos;
        return (buenos * getCostoBase()) + (defectuosos * getCostoBase() * 0.70);
    }

    @Override
    public double calcularPrecioSugerido() {
        return getCostoBase() * getFactorPrecio();
    }

    @Override
    public String getInformacion() {
        return "Ladrillo Macizo - Costo base: $" + getCostoBase();
    }
}

