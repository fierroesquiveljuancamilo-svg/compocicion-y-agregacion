/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresadeconstruccion;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class Contructora {
    private String nombre;
    private String direccion;
    private String telefono;
    private ArrayList<Proyecto>ManejaProyectos;
    
    public void Contructora(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public void ManejaProyectos(Proyecto ManejaProyectos){
        this.ManejaProyectos.add(ManejaProyectos);
    }

    public ArrayList<Proyecto> getManejaProyectos() {
        return ManejaProyectos;
    }

    public void setManejaProyectos(ArrayList<Proyecto> ManejaProyectos) {
        this.ManejaProyectos = ManejaProyectos;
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