/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.tallerautomotris;

/**
 *
 * @author Usuario
 */
public class Taller {
    
    private int  identidcacion;
    private String nombre;
    private String direccion;
    private String telefono;

    public Taller(int identidcacion, String nombre, String direccion, String telefono) {
        this.identidcacion = identidcacion;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public int getIdentidcacion() {
        return identidcacion;
    }

    public void setIdentidcacion(int identidcacion) {
        this.identidcacion = identidcacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
}
