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
public class Mecanico {
    private int identificion;
    private String nombre;
    private String apelllido;
    private String numero;
    private ArrayList<Taller>taller;

    public Mecanico(int identificion, String nombre, String apelllido, String numero) {
        this.identificion = identificion;
        this.nombre = nombre;
        this.apelllido = apelllido;
        this.numero = numero;
    }

    
    public void TraerTaller(Taller taller){
    this.taller.add(taller);
    }
    
    public int getIdentificion() {
        return identificion;
    }

    public void setIdentificion(int identificion) {
        this.identificion = identificion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApelllido() {
        return apelllido;
    }

    public void setApelllido(String apelllido) {
        this.apelllido = apelllido;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    
}
