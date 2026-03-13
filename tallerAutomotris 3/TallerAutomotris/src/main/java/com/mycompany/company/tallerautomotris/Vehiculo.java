/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.tallerautomotris;
import java.util.ArrayList;
import java.time.LocalDate;
/**
 *
 * @author Usuario
 */
public class Vehiculo {
    private String placa;
    private String modelo;
    private String marca;
    private int anio;
    private ArrayList<ordenesServicios> OrdenesServicios;

    public Vehiculo(String placa, String modelo, String marca, int anio) {
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.anio = anio;
    }
    
    public void TraerOrdenServicio(LocalDate fecha, String descripcionDelPloblema, String mecanicoAsignado){
    ordenesServicios OrdenesServicios = new ordenesServicios (fecha,descripcionDelPloblema,mecanicoAsignado);
    this.OrdenesServicios.add(OrdenesServicios);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    
    
    
}
