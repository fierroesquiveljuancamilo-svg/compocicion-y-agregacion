/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.empresaeventos;
import java.time.LocalDate;
import java.time.Duration;

/**
 *
 * @author Usuario
 */
public class Actividades {
    private LocalDate horaInicio;
    private Duration duracion;
    private String responsableAsignado;

    public Actividades(LocalDate horaInicio, Duration duracion, String responsableAsignado) {
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.responsableAsignado = responsableAsignado;
    }

    
    public LocalDate getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalDate horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Duration getDuracion() {
        return duracion;
    }

    public void setDuracion(Duration duracion) {
        this.duracion = duracion;
    }

    public String getResponsableAsignado() {
        return responsableAsignado;
    }

    public void setResponsableAsignado(String responsableAsignado) {
        this.responsableAsignado = responsableAsignado;
    }


}