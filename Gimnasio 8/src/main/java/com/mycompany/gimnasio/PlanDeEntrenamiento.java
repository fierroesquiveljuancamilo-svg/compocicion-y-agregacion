/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gimnasio;
import java.time.LocalDateTime;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class PlanDeEntrenamiento {
    private String nombre;
    private String objetivo;
    private LocalDateTime duracionSemanas;
    private ArrayList<Rutina>rutinasDelPlan;

    public PlanDeEntrenamiento(String nombre, String objetivo, LocalDateTime duracionSemanas) {
        this.nombre = nombre;
        this.objetivo = objetivo;
        this.duracionSemanas = duracionSemanas;
    }
public void rutinasDelPlan(String nombre, String frecuenciaSemanal){
    Rutina rutinasDelPlan = new Rutina(nombre,frecuenciaSemanal);
        this.rutinasDelPlan.add(rutinasDelPlan);
}
    public ArrayList<Rutina> getRutinasDelPlan() {
        return rutinasDelPlan;
    }

    public void setRutinasDelPlan(ArrayList<Rutina> rutinasDelPlan) {
        this.rutinasDelPlan = rutinasDelPlan;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public LocalDateTime getDuracionSemanas() {
        return duracionSemanas;
    }

    public void setDuracionSemanas(LocalDateTime duracionSemanas) {
        this.duracionSemanas = duracionSemanas;
    }
    
    
}
