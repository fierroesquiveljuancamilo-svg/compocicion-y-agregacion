/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gimnasio;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class Rutina {
    private String nombre;
    private String frecuenciaSemanal;
    private ArrayList<Ejercicio>ejercicioDeRutina;

    public Rutina(String nombre, String frecuenciaSemanal) {
        this.nombre = nombre;
        this.frecuenciaSemanal = frecuenciaSemanal;
    }
public void ejercicioDeRutina(String nombre, String serie, String repeticiones){
    Ejercicio ejercicioDeRutina = new Ejercicio(nombre, serie,repeticiones);
        this.ejercicioDeRutina.add(ejercicioDeRutina);
    
}

    public ArrayList<Ejercicio> getEjercicioDeRutina() {
        return ejercicioDeRutina;
    }

    public void setEjercicioDeRutina(ArrayList<Ejercicio> ejercicioDeRutina) {
        this.ejercicioDeRutina = ejercicioDeRutina;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFrecuenciaSemanal() {
        return frecuenciaSemanal;
    }

    public void setFrecuenciaSemanal(String frecuenciaSemanal) {
        this.frecuenciaSemanal = frecuenciaSemanal;
    }
    
    
}
