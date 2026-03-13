/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_odontologica;
import java.time.LocalDateTime;
/**
 *
 * @author Aprendiz
 */
public class Sesion {
    private LocalDateTime fecha;
    private String procedimientosRealizados;

    public Sesion(LocalDateTime fecha, String procedimientosRealizados) {
        this.fecha = fecha;
        this.procedimientosRealizados = procedimientosRealizados;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getProcedimientosRealizados() {
        return procedimientosRealizados;
    }

    public void setProcedimientosRealizados(String procedimientosRealizados) {
        this.procedimientosRealizados = procedimientosRealizados;
    }
    
    
}