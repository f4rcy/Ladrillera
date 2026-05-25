/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Modelo.Ladrillo;


public class Venta {
    private int idVenta;
    private String fecha;
    private Ladrillo tipoLadrillo;
    private int cantidadVendida;
    private double precioUnitarioVenta;
    private double ingreso;

    public Venta(int id, String fecha, Ladrillo tipoLadrillo, int cantidadVendida, double precioUnitarioVenta) {
        this.idVenta = id;
        this.fecha = fecha;
        this.tipoLadrillo = tipoLadrillo;
        setCantidadVendida(cantidadVendida);
        setPrecioUnitarioVenta(precioUnitarioVenta);
        this.ingreso = cantidadVendida * precioUnitarioVenta;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Ladrillo getTipoLadrillo() {
        return tipoLadrillo;
    }

    public void setTipoLadrillo(Ladrillo tipoLadrillo) {
        this.tipoLadrillo = tipoLadrillo;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(int cantidadVendida) {
        if(cantidadVendida<0){
        throw new IllegalArgumentException("Debe ser mayor a 0");
        }
        this.cantidadVendida = cantidadVendida;
    }

    public double getPrecioUnitarioVenta() {
        return precioUnitarioVenta;
    }

    public void setPrecioUnitarioVenta(double precioUnitarioVenta) {
        if (precioUnitarioVenta <= 0)
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        this.precioUnitarioVenta = precioUnitarioVenta;
    }

    public double getIngreso() {
        return ingreso;
    }

    public void setIngreso(double ingreso) {
        this.ingreso = ingreso;
    }
    
    
}


   