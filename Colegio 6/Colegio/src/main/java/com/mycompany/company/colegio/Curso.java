/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.colegio;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Curso {
    private String nombre;
    private String codigo;
    private ArrayList<Evaluaciones>evaluaciones;

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }
    
    public void TraerEvaluciones(LocalDate fecha, int calificaciones, String comentarios){
        Evaluaciones evaluaciones = new Evaluaciones(fecha,calificaciones,comentarios);
        this.evaluaciones.add(evaluaciones);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    
}
