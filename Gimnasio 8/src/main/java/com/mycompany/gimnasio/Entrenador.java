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
public class Entrenador {
    private String nombre;
    private String especialidad;
    private String telefono;
    private ArrayList<Cliente>clientesAsignados;

    public Entrenador(String nombre, String especialidad, String telefono) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
    }

    public void clientesAsignados(Cliente clientesAsignados){
        this.clientesAsignados.add(clientesAsignados);
        
    }
    
    public ArrayList<Cliente> getClientesAsignados() {
        return clientesAsignados;
    }

    public void setClientesAsignados(ArrayList<Cliente> clientesAsignados) {
        this.clientesAsignados = clientesAsignados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
}
