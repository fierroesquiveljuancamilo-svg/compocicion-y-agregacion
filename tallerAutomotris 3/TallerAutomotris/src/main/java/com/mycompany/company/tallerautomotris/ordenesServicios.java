/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.tallerautomotris;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class ordenesServicios {
    private LocalDate fecha;
    private String descripcionDelPloblema;
    private String mecanicoAsignado;
    private ArrayList<Trabajos>trabajos;

    public ordenesServicios(LocalDate fecha, String descripcionDelPloblema, String mecanicoAsignado) {
        this.fecha = fecha;
        this.descripcionDelPloblema = descripcionDelPloblema;
        this.mecanicoAsignado = mecanicoAsignado;
    }
    
    
    public void TreaerTrabajos(String descripcion, LocalDate fechaInicio, double costoManoobra){
    Trabajos trabajos = new Trabajos (descripcion,fechaInicio,costoManoobra);
    this.trabajos.add(trabajos);
    }
    
    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcionDelPloblema() {
        return descripcionDelPloblema;
    }

    public void setDescripcionDelPloblema(String descripcionDelPloblema) {
        this.descripcionDelPloblema = descripcionDelPloblema;
    }

    public String getMecanicoAsignado() {
        return mecanicoAsignado;
    }

    public void setMecanicoAsignado(String mecanicoAsignado) {
        this.mecanicoAsignado = mecanicoAsignado;
    }
    
    
}
