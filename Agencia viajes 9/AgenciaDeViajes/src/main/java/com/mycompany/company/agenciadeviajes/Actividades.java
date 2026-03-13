/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.agenciadeviajes;
import java.time.LocalDateTime;
/**
 *
 * @author Usuario
 */
public class Actividades {
    private String nombre;
    private String descripcion;
    private LocalDateTime duracion;

    public Actividades(String nombre, String descripcion, LocalDateTime duracion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = duracion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getDuracion() {
        return duracion;
    }

    public void setDuracion(LocalDateTime duracion) {
        this.duracion = duracion;
    }
    
    
}
