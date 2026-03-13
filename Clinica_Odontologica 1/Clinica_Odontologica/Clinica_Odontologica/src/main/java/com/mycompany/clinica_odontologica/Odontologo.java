/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_odontologica;

import java.util.ArrayList;

/**
 *
 * @author Aprendiz
 */
public class Odontologo {
    private String nombre;
    private String especialidad;
    private double numeroTarjetaProfesional;
    private ArrayList<Sesion>odontologoRealizaSesion;
    
    public Odontologo(String Nombre, String Especialidad, double NumeroTarjetaProfesional) {
        this.nombre =  Nombre;
        this.especialidad = Especialidad;
        this.numeroTarjetaProfesional = NumeroTarjetaProfesional;
    }

    public void odontólogoRealizaSesión(Sesion odontólogoRealizaSesión) {
        this.odontologoRealizaSesion.add(odontólogoRealizaSesión);
        
    }
    
    public ArrayList<Sesion> getOdontologoRealizaSesion() {
        return odontologoRealizaSesion;
    }

    public void setOdontologoRealizaSesion(ArrayList<Sesion> odontologoRealizaSesion) {
        this.odontologoRealizaSesion = odontologoRealizaSesion;
    }

    public String getombre(){
    return nombre;
}
 public void setNombre(String nombre) {
    this.nombre = nombre;

    }
 
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void especialidad( String especialidad) {
       this.especialidad = especialidad;
    }

    public double getnumeroTarjetaProfesional() {
        return numeroTarjetaProfesional;
    }

    public void setNumeroTarjetaProfesional(double NumeroTarjetaProfesional) {
        this.numeroTarjetaProfesional = NumeroTarjetaProfesional;
    }
    
}