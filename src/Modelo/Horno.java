/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class Horno {
    private String codigo;
    private int temperaturaMaxima;
    private String estado;

    public Horno(String codigo, int temperaturaMaxima, String estado) {
        this.codigo = codigo;
        this.temperaturaMaxima = temperaturaMaxima;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getTemperaturaMaxima() {
        return temperaturaMaxima;
    }

    public void setTemperaturaMaxima(int temperaturaMaxima) {
        if(temperaturaMaxima<=0){
            throw new IllegalArgumentException("Debe ser mayor a 0 y no debe estar vacio");
        }
        this.temperaturaMaxima = temperaturaMaxima;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return codigo + " (max: " + temperaturaMaxima + "°C) - " + estado;
    }
    
    
}
