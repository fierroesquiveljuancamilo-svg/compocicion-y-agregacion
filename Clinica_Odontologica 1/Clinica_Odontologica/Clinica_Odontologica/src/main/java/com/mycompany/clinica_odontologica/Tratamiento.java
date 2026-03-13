/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_odontologica;

import java.time.LocalDateTime;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class Tratamiento {
    private LocalDateTime fechaDeInicio;
    private LocalDateTime fechaDeFin;
    private String diagnostico;
    private double costo;
    private ArrayList<Sesion>compuestoPor;

    public Tratamiento(LocalDateTime fechaDeInicio, LocalDateTime fechaDeFin, String diagnostico, double costo) {
        this.fechaDeInicio = fechaDeInicio;
        this.fechaDeFin = fechaDeFin;
        this.diagnostico = diagnostico;
        this.costo = costo;
    }

    public void compuestoPor(LocalDateTime fecha, String procedimientosRealizados){
        Sesion compuestoPor = new Sesion(fecha,procedimientosRealizados);
        this.compuestoPor.add(compuestoPor);
        
    }
    
    public ArrayList<Sesion> getCompuestoPor() {
        return compuestoPor;
    }

    public void setCompuestoPor(ArrayList<Sesion> compuestoPor) {
        this.compuestoPor = compuestoPor;
    }

    public LocalDateTime getFechaDeInicio() {
        return fechaDeInicio;
    }

    public void setFechaDeInicio(LocalDateTime fechaDeInicio) {
        this.fechaDeInicio = fechaDeInicio;
    }

    public LocalDateTime getFechaDeFin() {
        return fechaDeFin;
    }

    public void setFechaDeFin(LocalDateTime fechaDeFin) {
        this.fechaDeFin = fechaDeFin;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
    
    
}
