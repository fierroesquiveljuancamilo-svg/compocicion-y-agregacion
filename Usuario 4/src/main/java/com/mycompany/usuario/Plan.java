/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.usuario;

/**
 *
 * @author Aprendiz
 */
public class Plan {
    private String nombre;
    private double precioMensual;
    private String benefisios;

    public Plan(String nombre, double precioMensual, String benefisios) {
        this.nombre = nombre;
        this.precioMensual = precioMensual;
        this.benefisios = benefisios;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioMensual() {
        return precioMensual;
    }

    public void setPrecioMensual(double precioMensual) {
        this.precioMensual = precioMensual;
    }

    public String getBenefisios() {
        return benefisios;
    }

    public void setBenefisios(String benefisios) {
        this.benefisios = benefisios;
    }
    
    
}
