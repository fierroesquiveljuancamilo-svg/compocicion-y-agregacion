/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.colegio;
import java.time.LocalDate;
/**
 *
 * @author Usuario
 */
public class Evaluaciones {
    private LocalDate fecha;
    private  int calificaciones;
    private String comentarios;

    public Evaluaciones(LocalDate fecha, int calificaciones, String comentarios) {
        this.fecha = fecha;
        this.calificaciones = calificaciones;
        this.comentarios = comentarios;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getCalificaciones() {
        return calificaciones;
    }

    public void setCalificaciones(int calificaciones) {
        this.calificaciones = calificaciones;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    
    
}
