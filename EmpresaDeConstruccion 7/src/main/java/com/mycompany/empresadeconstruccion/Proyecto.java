/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresadeconstruccion;
import java.util.ArrayList;
import java.time.LocalTime;
/**
 *
 * @author Aprendiz
 */
public class Proyecto {
    private String nombre;
    private String ubicacion;
    private double presupuesto;
    private ArrayList<Ingeniero>equipoIngeniero;
    private ArrayList<Etapa>fasesDelProyecto;

    public Proyecto(String nombre, String ubicacion, double presupuesto) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.presupuesto = presupuesto;
    }

    public void equipoIngenieros (Ingeniero equipoIngenieros) {
        this.equipoIngeniero.add(equipoIngenieros);
        
        
    }
    
    public void fasesDelProyecto(String nombre, LocalTime fechaInicion, LocalTime fechaFin, boolean estado){
        Etapa fasesDelProyecto = new Etapa(nombre, fechaInicion, fechaFin, estado);
                this.fasesDelProyecto.add(fasesDelProyecto);
    
    
}

    public ArrayList<Ingeniero> getEquipoIngeniero() {
        return equipoIngeniero;
    }

    public void setEquipoIngeniero(ArrayList<Ingeniero> equipoIngeniero) {
        this.equipoIngeniero = equipoIngeniero;
    }

    public ArrayList<Etapa> getFasesDelProyecto() {
        return fasesDelProyecto;
    }

    public void setFasesDelProyecto(ArrayList<Etapa> fasesDelProyecto) {
        this.fasesDelProyecto = fasesDelProyecto;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }
    
    
  
}
