/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.empresaeventos;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Eventos {
        private String nombre;
        private LocalDate fecha;
        private String lugar;
        private ArrayList<Proveedor>proveedor;
        private ArrayList<Actividades>actividades;        

    public Eventos(String nombre, LocalDate fecha, String lugar) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
    }
    // aqui creamos la agregacion de Proveedor
    public void TraerProvedor(Proveedor proveedor){
    this.proveedor.add(proveedor);
    }
    
    //aqui creamos la Compocicion de Actividadea
    public void TraerActividades(LocalDate horaInicio, Duration duracion, String responsableAsignado){
    Actividades actividades = new Actividades(horaInicio,duracion,responsableAsignado);
    this.actividades.add(actividades);
    }
    
    public String getNombre() {
        return nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
            
        
}
