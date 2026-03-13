/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.tallerautomotris;
import java.time.LocalDate;
/**
 *
 * @author Usuario
 */
public class Trabajos {
    
    private String descripcion;
    private LocalDate fechaInicio;
    private  double costoManoobra;

    public Trabajos(String descripcion, LocalDate fechaInicio, double costoManoobra) {
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.costoManoobra = costoManoobra;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public double getCostoManoobra() {
        return costoManoobra;
    }

    public void setCostoManoobra(double costoManoobra) {
        this.costoManoobra = costoManoobra;
    }
    
    
}
