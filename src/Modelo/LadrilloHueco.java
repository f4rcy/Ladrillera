/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class LadrilloHueco extends Ladrillo{
    public LadrilloHueco() {
        super(2, "Hueco", 1000, 1.4);
    }

    @Override
    public double calcularCostoProduccion(int cantidad, int defectuosos) {
        int buenos = cantidad - defectuosos;
        return (buenos * getCostoBase()) + (defectuosos * getCostoBase() * 0.60);
    }

    @Override
    public double calcularPrecioSugerido() {
        return getCostoBase() * getFactorPrecio();
    }

    @Override
    public String getInformacion() {
        return "Ladrillo Hueco - Costo base: $" + getCostoBase();
    }
}
