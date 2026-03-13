/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.colegio;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Estudiantes {
    private String nombre;
    private String apellido;
    private ArrayList<Curso>curso;

    public Estudiantes(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    public void TraerCursos(Cursos curso){
        this.curso.add(curso);
    
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    
 }
