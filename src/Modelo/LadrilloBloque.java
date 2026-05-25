/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class LadrilloBloque extends Ladrillo{
    
    public LadrilloBloque() {
        super(3, "Bloque", 1800, 1.6);
    }

    @Override
    public double calcularCostoProduccion(int cantidad, int defectuosos) {
        int buenos = cantidad - defectuosos;
        return (buenos * getCostoBase()) + (defectuosos * getCostoBase() * 0.80);
    }

    @Override
    public double calcularPrecioSugerido() {
        return getCostoBase() * getFactorPrecio();
    }

    @Override
    public String getInformacion() {
        return "Ladrillo Bloque - Costo base: $" + getCostoBase();
    }
}

