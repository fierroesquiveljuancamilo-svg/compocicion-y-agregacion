/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.usuario;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class Usuario {
    private String nombre;
    private String correo;
    private boolean estado;
    private ArrayList<Plan>Suscripcion;

 public void Usuario(String nombre, String correo, boolean estado) {
    this.nombre = nombre;
    this.correo = correo;
    this.estado = estado;
    
}

 public void Suscripcion( Plan Suscripcion){
     this.Suscripcion.add(Suscripcion);
 
 }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }


}