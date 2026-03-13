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
public class Cliente {
    private String nombre;
    private String documento;
    private String telefono;
    private ArrayList<PlanDeEntrenamiento>planesContratados;

    public Cliente(String nombre, String documento, String telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
    }
public void planesContratados(String nombre, String objetivo, LocalDateTime duracionSemanas){
    PlanDeEntrenamiento planesContratados = new PlanDeEntrenamiento(nombre,objetivo,duracionSemanas);
    this.planesContratados.add(planesContratados);
    
}

    public ArrayList<PlanDeEntrenamiento> getPlanesContratados() {
        return planesContratados;
    }

    public void setPlanesContratados(ArrayList<PlanDeEntrenamiento> planesContratados) {
        this.planesContratados = planesContratados;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
}
