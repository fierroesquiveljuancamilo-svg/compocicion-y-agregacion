/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.tallerautomotris;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Propietario {
    private String name;
    private String numeroIdentificacion;
    private ArrayList <Vehiculo> vehiculo;

    public Propietario(String name, String numeroIdentificacion) {
        this.name = name;
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public void TraerVehiculo(String placa, String modelo, String marca, int anio){
    Vehiculo vehiculo = new Vehiculo(placa,modelo,marca,anio);
    this.vehiculo.add(vehiculo);
    }
    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }
    
    
}
