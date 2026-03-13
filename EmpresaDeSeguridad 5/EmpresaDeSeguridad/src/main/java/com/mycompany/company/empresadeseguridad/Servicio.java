/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.empresadeseguridad;
import java.time.LocalDate;
 import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Servicio {
    private LocalDate fechaInicio;
    private LocalDate duracion;
    private String empresasContratadas;
    private ArrayList<Guardias>guardias;
    private ArrayList<TurnosDiarios>turnosdiarios;
    
    public Servicio(LocalDate fechaInicio, LocalDate duracion, String empresasContratadas) {
        this.fechaInicio = fechaInicio;
        this.duracion = duracion;
        this.empresasContratadas = empresasContratadas;
    }

    public void TraerGuardias(Guardias guardias){
    this.guardias.add(guardias);
    }
    
    public void TraerTurnosDiarios(LocalDate fechaInicio, LocalDate fechaFin){
    TurnosDiarios turnosdiarios = new TurnosDiarios(fechaInicio,fechaFin);
    this.turnosdiarios.add(turnosdiarios);
    }
    
    
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getDuracion() {
        return duracion;
    }

    public void setDuracion(LocalDate duracion) {
        this.duracion = duracion;
    }

    public String getEmpresasContratadas() {
        return empresasContratadas;
    }

    public void setEmpresasContratadas(String empresasContratadas) {
        this.empresasContratadas = empresasContratadas;
    }
    
    
}
