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
public class Docente {
    private String nombre;
    private String apellido;
    private int identificacion;
    private String materia;
    private ArrayList<Curso>curso;

    public Docente(String nombre, String apellido, int identificacion, String materia) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.identificacion = identificacion;
        this.materia = materia;
    }
    
    
    public void TraerCurso(Curso curso){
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

    public int getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(int identificacion) {
        this.identificacion = identificacion;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
    
    
}
