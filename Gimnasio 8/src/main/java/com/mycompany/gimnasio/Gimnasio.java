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
public class Gimnasio {
    private String nombre;
    private String direccion;
    private ArrayList<Cliente>membresia;
    private ArrayList<Entrenador>especializacion;

    public Gimnasio(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }
public void  menbresias(Cliente membresia){
    this.membresia.add(membresia);
    
}
public void especializacion(Entrenador especializacion){
    this.especializacion.add(especializacion);
    
}

    public ArrayList<Cliente> getMembresia() {
        return membresia;
    }

    public void setMembresia(ArrayList<Cliente> membresia) {
        this.membresia = membresia;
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
    
    
   
}
