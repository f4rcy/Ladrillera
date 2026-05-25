
package Modelo;

import Modelo.Horno;
import Modelo.Ladrillo;
import Modelo.Operario;

public class Produccion {
    
    private int idProduccion;
    private String fecha;
    private Operario operario;
    private Ladrillo tipoLadrillo;
    private Horno horno;
    private int cantidadProducida;
    private int cantidadDefectuosos;
    private double costoTotal;

    
    public Produccion(int id, String fecha, Operario operario, Ladrillo tipoLadrillo,Horno horno, int cantidadProducida, int cantidadDefectuosos) {
    this.idProduccion = id;
    this.fecha = fecha;
    this.operario = operario;
    this.tipoLadrillo = tipoLadrillo;
    this.horno = horno;
    setCantidadProducida(cantidadProducida);
    setCantidadDefectuosos(cantidadDefectuosos);
    this.costoTotal = calcularCosto();
}

    public int getIdProduccion() {
        return idProduccion;
    }

    public void setIdProduccion(int idProduccion) {
        this.idProduccion = idProduccion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Operario getOperario() {
        return operario;
    }

    public void setOperario(Operario operario) {
        this.operario = operario;
    }

    public Ladrillo getTipoLadrillo() {
        return tipoLadrillo;
    }

    public void setTipoLadrillo(Ladrillo tipoLadrillo) {
        this.tipoLadrillo = tipoLadrillo;
    }

    public Horno getHorno() {
        return horno;
    }

    public void setHorno(Horno horno) {
        this.horno = horno;
    }

    public int getCantidadProducida() {
        return cantidadProducida;
    }

    public void setCantidadProducida(int cantidadProducida) {
        if(cantidadProducida<=0){
            throw new IllegalArgumentException("Debe ser mayor a 0");
        }
        this.cantidadProducida = cantidadProducida;
    }

    public int getCantidadDefectuosos() {
        return cantidadDefectuosos;
    }

    public void setCantidadDefectuosos(int cantidadDefectuosos) {
        if (cantidadDefectuosos < 0)
            throw new IllegalArgumentException("Los defectuosos no pueden ser negativos");
        if (cantidadDefectuosos > cantidadProducida)
            throw new IllegalArgumentException("Los defectuosos no pueden superar lo producido");
        this.cantidadDefectuosos = cantidadDefectuosos;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }

    public double calcularCosto() {
        return tipoLadrillo.calcularCostoProduccion(cantidadProducida, cantidadDefectuosos);
    }
}
    
   
