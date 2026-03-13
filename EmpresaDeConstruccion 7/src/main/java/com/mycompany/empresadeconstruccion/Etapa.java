/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresadeconstruccion;
import java.time.LocalTime;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class Etapa {
    private String nombre;
    private LocalTime fechaInicion;
    private LocalTime fechaFin;
    private boolean estado;
    private ArrayList<Actividad>actividadesDeEtapa;

    public Etapa(String nombre, LocalTime fechaInicion, LocalTime fechaFin, boolean estado) {
        this.nombre = nombre;
        this.fechaInicion = fechaInicion;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }
public void actividadesDeEtapa(String nombre, int duracionEstimada, String descripcion) {
    Actividad actividaddesDeEtapa = new Actividad(nombre, duracionEstimada, descripcion);
    this.actividadesDeEtapa.add(actividaddesDeEtapa);
    
    
}

    public ArrayList<Actividad> getActividadesDeEtapa() {
        return actividadesDeEtapa;
    }

    public void setActividadesDeEtapa(ArrayList<Actividad> actividadesDeEtapa) {
        this.actividadesDeEtapa = actividadesDeEtapa;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalTime getFechaInicion() {
        return fechaInicion;
    }

    public void setFechaInicion(LocalTime fechaInicion) {
        this.fechaInicion = fechaInicion;
    }

    public LocalTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    
}
